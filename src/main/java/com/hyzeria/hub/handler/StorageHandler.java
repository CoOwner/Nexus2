package com.hyzeria.hub.handler;

import com.mongodb.MongoClient;
import com.mongodb.MongoClientURI;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import lombok.Getter;
import org.bson.Document;

/**
 * @author Emily
 * @since 11/9/2021
 */

@Getter
public class StorageHandler {

    private final MongoClient client;
    private final MongoDatabase database;

    private final MongoCollection<Document> playerCollection;

    public StorageHandler() {
        this.client = new MongoClient(new MongoClientURI("mongodb://45.41.241.70:27017"));

        this.database = this.client.getDatabase("Nexus");
        this.playerCollection = this.database.getCollection("nexus_players");
    }
}