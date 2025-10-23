package com.empresa.crudmixto.entity;

import org.springframework.data.annotation.Id; // Importación de MongoDB
import org.springframework.data.mongodb.core.mapping.Document; // Importación de MongoDB
import java.util.Set;

// Anotación clave para MongoDB: define la colección
@Document(collection = "users") 
public class User {

    // @Id de Spring Data, y el tipo debe ser String para MongoDB
    @Id 
    private String id; 

    private String username;
    private String password;

    // MongoDB maneja Set<String> de forma nativa en el documento
    private Set<String> roles;

    // Constructores (mantener Long en getId/setId si el frontend lo requiere, pero el campo 'id' debe ser String)
    public User() {}

    public User(String username, String password, Set<String> roles) {
        this.username = username;
        this.password = password;
        this.roles = roles;
    }

    // Getters y Setters
    public String getId() { // Cambiar el tipo de retorno a String
        return id;
    }

    public void setId(String id) { // Cambiar el tipo de parámetro a String
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Set<String> getRoles() {
        return roles;
    }

    public void setRoles(Set<String> roles) {
        this.roles = roles;
    }
}