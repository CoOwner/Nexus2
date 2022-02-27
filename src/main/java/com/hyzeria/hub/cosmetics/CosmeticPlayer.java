package com.hyzeria.hub.cosmetics;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.hyzeria.hub.Hub;
import com.hyzeria.hub.cosmetics.armor.ArmorOutfit;
import com.hyzeria.hub.cosmetics.armor.ArmorPart;
import com.hyzeria.hub.cosmetics.particle.format.ParticleFormat;
import com.hyzeria.hub.cosmetics.particle.ParticleType;
import com.hyzeria.hub.cosmetics.pet.Pet;
import com.mongodb.client.model.ReplaceOptions;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.bson.Document;

import java.util.UUID;

import static com.mongodb.client.model.Filters.eq;

@RequiredArgsConstructor
public class CosmeticPlayer {

    private static final JsonParser JSON_PARSER = new JsonParser();

    private final UUID uuid;

    @Getter @Setter
    private ArmorOutfit armorOutfit;

    @Getter @Setter
    private ParticleFormat particleFormat;

    @Getter @Setter
    private ParticleType particleType;

    @Getter @Setter
    private Pet activePet;

    @Getter
    private final ArmorPart[] parts = new ArmorPart[4];

    public void load() {
        Document document = Hub.getInstance().getCosmeticManager().getCosmeticsCollection()
                .find(eq("uuid", this.uuid.toString())).first();

        this.fillParts();

        if(document == null) {
            this.save();
            return;
        }


        this.armorOutfit = ArmorOutfit.getOutfit(document.getString("armor_outfit"));

        JsonArray array = JSON_PARSER.parse(document.getString("armor_parts")).getAsJsonArray();
        for(JsonElement element : array) {
            JsonObject part = element.getAsJsonObject();

            ArmorPart armorPart = this.parts[part.get("index").getAsInt()];
            armorPart.setValue(part.get("status").getAsBoolean());
            armorPart.setEnchanted(part.get("enchanted").getAsBoolean());
        }

        this.particleFormat = ParticleFormat.getFormat(document.getString("particle_format"));
        this.particleType = ParticleType.getType(document.getString("particle_type"));
        this.activePet = Hub.getInstance().getPetManager().getPet(document.getString("pet"));
    }

    public void save() {
        Document document = new Document();
        document.put("uuid", this.uuid.toString());

        document.put("armor_outfit", this.armorOutfit != null ? this.armorOutfit.name() : null);

        JsonArray array = new JsonArray();
        for(int index = 0; index < this.parts.length; index++) {
            JsonObject part = new JsonObject();
            part.addProperty("index", index);

            ArmorPart armorPart = this.parts[index];
            part.addProperty("status", armorPart.isValue());
            part.addProperty("enchanted", armorPart.isEnchanted());

            array.add(part);
            Hub.getInstance().logConsole("&4[NEXUS-DEBUG] &eSaving part: " + part.toString());
            Hub.getInstance().logConsole("&4[NEXUS-DEBUG] &eSaving Player Data: " + document.toJson());
            Hub.getInstance().logConsole("&4[NEXUS-DEBUG] &eSaving data: " + array.toString());
        }

        document.put("armor_parts", array.toString());
        document.put("particle_format", this.particleFormat != null ? this.particleFormat.name() : null);
        document.put("particle_type", this.particleType != null ? this.particleType.name() : null);
        document.put("pet", this.activePet != null ? this.activePet.getName() : null);

        Hub.getInstance().getCosmeticManager().getCosmeticsCollection().replaceOne(
                eq("uuid", this.uuid.toString()),
                document,
                new ReplaceOptions().upsert(true)
        );
        Hub.getInstance().logConsole("&4[NEXUS-DEBUG] &eSaving Player Data: " + document.toJson());
    }

    public void fillParts() {
        for(int i = 0; i < this.parts.length; i++) {
            this.parts[i] = new ArmorPart();
        }
    }
}
