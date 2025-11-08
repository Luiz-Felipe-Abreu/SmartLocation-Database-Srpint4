package com.example.app.db;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class MongoConnectionFactory {

    @Value("${mongo.uri}")
    private String uri;

    public MongoClient getClient() {
        return MongoClients.create(uri);
    }
}
