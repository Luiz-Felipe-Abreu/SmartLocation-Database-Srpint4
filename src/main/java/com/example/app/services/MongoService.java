package com.example.app.services;

import com.example.app.db.MongoConnectionFactory;
import com.google.gson.*;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;

import org.bson.Document;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.FileReader;
import java.io.Reader;

@Service
public class MongoService {

    @Value("${mongo.db}")
    private String dbName;

    private final MongoConnectionFactory factory;

    public MongoService(MongoConnectionFactory factory) {
        this.factory = factory;
    }

    public String importar() throws Exception {

        MongoClient client = factory.getClient();
        MongoDatabase db = client.getDatabase(dbName);
        MongoCollection<Document> col = db.getCollection("motos");

        col.drop();

        Reader reader = new FileReader("motos.json");
        JsonArray array = JsonParser.parseReader(reader).getAsJsonArray();

        for (JsonElement e : array) {
            Document doc = Document.parse(e.toString());
            col.insertOne(doc);
        }

        client.close();
        return "Importação para MongoDB concluída!";
    }
}
