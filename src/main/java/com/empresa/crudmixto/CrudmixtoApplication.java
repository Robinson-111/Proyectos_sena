package com.empresa.crudmixto;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories; // Importación JPA
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories; // Importación MongoDB

@SpringBootApplication
@EnableJpaRepositories(basePackages = "com.empresa.crudmixto.repository")
@EnableMongoRepositories(basePackages = "com.empresa.crudmixto.repository")
public class CrudmixtoApplication {

    public static void main(String[] args) {
        SpringApplication.run(CrudmixtoApplication.class, args);
    } 
}