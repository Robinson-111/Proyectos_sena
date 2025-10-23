package com.empresa.crudmixto.config;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.config.AbstractMongoClientConfiguration;
import org.springframework.lang.NonNull;

@Configuration
public class MongoConfig extends AbstractMongoClientConfiguration {

    @Override
    @NonNull
    protected String getDatabaseName() {
        return "empresa"; // El nombre de la base de datos se extrae de la URL
    }

    @Override
    @NonNull
    public MongoClient mongoClient() {
        // Cadena de conexión actualizada
        return MongoClients.create("mongodb+srv://fullsena:Sena2025@servidorfull.kqfzecp.mongodb.net/empresa?retryWrites=true&w=majority&appName=SERVIDORFULL");
    }
}