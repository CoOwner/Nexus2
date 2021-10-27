package com.hyzeria.hub.util;

import com.google.common.base.Joiner;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import rip.mine.spartan.util.ItemBuilder;
import lombok.Getter;
import net.minecraft.server.v1_8_R3.GameProfileSerializer;
import net.minecraft.server.v1_8_R3.MinecraftServer;
import net.minecraft.server.v1_8_R3.NBTTagCompound;
//import net.minecraft.util.com.mojang.authlib.GameProfile;
//import net.minecraft.util.com.mojang.authlib.properties.Property;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftItemStack;
import org.bukkit.inventory.ItemStack;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.*;
import java.util.logging.Level;

public class GameProfileUtil {

    @Getter
    private static final Map<String, GameProfile> skinCache = Maps.newHashMap();

    public static GameProfile loadGameProfile(UUID uniqueId, String skinName) {
        GameProfile profile = skinCache.get(skinName.toLowerCase());

        BufferedReader reader = null;
        try {
            if(profile == null || !profile.getProperties().containsKey("textures")) {
                URL url = new URL( "https://sessionserver.mojang.com/session/minecraft/profile/" + uniqueId.toString().replace("-", "") + "?unsigned=false");
                HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                connection.addRequestProperty("User-Agent", "Core");
                connection.setDoOutput(true);
                connection.connect();

                if(connection.getResponseCode() == 200) {
                    reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));

                    String line;
                    List<String> lines = Lists.newArrayList();

                    while ((line = reader.readLine()) != null) {
                        lines.add(line);
                    }

                    String response = Joiner.on("\n").join(lines);

                    JsonObject object = new JsonParser().parse(response).getAsJsonObject();
                    skinName = object.get("name").getAsString();

                    if(profile == null) {
                        profile = new GameProfile(uniqueId, skinName);
                    }

                    JsonArray array = object.get("properties").getAsJsonArray();
                    for(Object obj : array) {
                        JsonObject property = (JsonObject) obj;
                        String propertyName = property.get("name").getAsString();

                        profile.getProperties().put(propertyName, new Property(propertyName, property.get("value").getAsString(), property.get("signature").getAsString()));
                    }

                    skinCache.put(skinName.toLowerCase(), profile);
                    MinecraftServer.getServer().getUserCache().a(profile);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if(reader != null) {
                try {
                    reader.close();
                } catch (IOException ignored) {

                }
            }
        }

        return profile;
    }

    public static GameProfile setName(GameProfile gameProfile, String newName) {
        try {
            Field modifiersField = Field.class.getDeclaredField("modifiers");

            AccessController.doPrivileged((PrivilegedAction) () -> {
                modifiersField.setAccessible(true);
                return null;
            });

            Field nameField = GameProfile.class.getDeclaredField("name");
            modifiersField.setInt(nameField, nameField.getModifiers() & ~Modifier.FINAL);
            nameField.setAccessible(true);
            nameField.set(gameProfile, newName);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return gameProfile;
    }

    public static GameProfile clone(GameProfile gameProfile) {
        GameProfile newProfile = new GameProfile(gameProfile.getId(), gameProfile.getName());
        newProfile.getProperties().putAll(gameProfile.getProperties());
        return newProfile;
    }

    public static ItemStack getHead(String skinName) {
        ItemStack stack = ItemBuilder.of(Material.SKULL_ITEM)
                .data((short) 3)
                .setLore(Collections.singletonList("")).build();

        GameProfile gameProfile = getProfile(skinName);
        if(gameProfile == null) {
            Bukkit.getLogger().log(Level.WARNING, "No skin found by name -> " + skinName + "!");
            return stack;
        }

        net.minecraft.server.v1_8_R3.ItemStack item = CraftItemStack.asNMSCopy(stack);
        NBTTagCompound nbtTagCompound = new NBTTagCompound();
        GameProfileSerializer.serialize(nbtTagCompound, gameProfile);
        NBTTagCompound itemNbtTag = item.getTag();
        itemNbtTag.set("SkullOwner", nbtTagCompound);
        return CraftItemStack.asCraftMirror(item);
    }

    private static GameProfile getProfile(String skinName) {
        Map<String, UUID> fetched;

        try {
            fetched = new UUIDFetcher(Collections.singletonList(skinName)).call();
        } catch (Exception ignored) {
            return null;
        }

        return fetched.values().stream()
                .findFirst()
                .map(uuid -> GameProfileUtil.loadGameProfile(uuid, skinName))
                .orElse(null);
    }
}
