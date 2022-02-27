package com.hyzeria.hub.handler;

import com.hyzeria.hub.Hub;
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
        Hub.getInstance().logConsole("&c[&aMongoDB&c] &etrying to connect to &612.19.0.1:27017");
        this.client = new MongoClient(new MongoClientURI("mongodb://172.19.0.1:27017"));
        Hub.getInstance().logConsole("&c[&aMongoDB&c] &eConnected to &612.19.0.1:27017");
        Hub.getInstance().logConsole("&c[&aMongoDB&c] &etrying to connect to the database...");
        this.database = this.client.getDatabase("Nexus");
        Hub.getInstance().logConsole("&c[&aMongoDB&c] &eUsing database: &6Nexus");
        this.playerCollection = this.database.getCollection("nexus_players");
        Hub.getInstance().logConsole("&c[&aMongoDB&c] &eUsing collection: &6nexus_players");
    }

}