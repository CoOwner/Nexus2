package com.hyzeria.hub.cosmetics;

import com.google.common.collect.Maps;
import com.hyzeria.hub.Hub;
import com.hyzeria.hub.cosmetics.armor.ArmorRunnable;
import com.hyzeria.hub.cosmetics.particle.format.ParticleFormat;
import com.hyzeria.hub.cosmetics.particle.format.impl.*;
import com.mongodb.Mongo;
import com.mongodb.MongoClient;
import com.mongodb.MongoClientURI;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import rip.mine.pivot.Pivot;
import com.mongodb.client.MongoCollection;
import com.hyzeria.hub.handler.StorageHandler;
import lombok.Getter;
import org.bson.Document;
import org.bukkit.entity.Player;

import java.util.Map;
import java.util.UUID;

public class CosmeticManager {

    private final Map<UUID, CosmeticPlayer> cosmeticPlayerMap;

    @Getter
    private final MongoCollection<Document> cosmeticsCollection;


    MongoClient mongoClient = new MongoClient(new MongoClientURI("mongodb://45.41.241.70:27017"));
    MongoDatabase database = mongoClient.getDatabase("Nexus");



    public CosmeticManager(Hub plugin) {
        this.cosmeticPlayerMap = Maps.newHashMap();
        this.cosmeticsCollection = database.getCollection("hub_cosmetics");

        plugin.getServer().getScheduler().runTaskTimerAsynchronously(plugin, new ArmorRunnable(plugin), 20L, 1L);

        ParticleFormat.TRAIL.setParticleFormatType(new TrailFormat());
        ParticleFormat.SPIRAL.setParticleFormatType(new SpiralFormat());
        ParticleFormat.DOUBLE_SPIRAL.setParticleFormatType(new DoubleSpiralFormat());
        ParticleFormat.HALO.setParticleFormatType(new HaloFormat());
        ParticleFormat.CHROMA.setParticleFormatType(new ChromaFormat());
    }

    public void createData(UUID uuid) {
        CosmeticPlayer cosmeticPlayer = new CosmeticPlayer(uuid);
        cosmeticPlayer.load();

        this.cosmeticPlayerMap.putIfAbsent(uuid, cosmeticPlayer);
    }

//    public CosmeticManager() {
//        final long milli = System.currentTimeMillis();
//
//
//        final long finalMilli = System.currentTimeMillis() - milli;
//
//        System.out.println("[Mongo] Initialized Mongo in " + finalMilli + "ms!");
//    }

    public CosmeticPlayer removeData(Player player) {
        return this.cosmeticPlayerMap.remove(player.getUniqueId());
    }

    public CosmeticPlayer getCosmeticPlayer(Player player) {
        return this.cosmeticPlayerMap.get(player.getUniqueId());
    }

    public CosmeticPlayer getCosmeticPlayer(UUID uuid) {
        return this.cosmeticPlayerMap.get(uuid);
    }
}
