package com.empresa.crudmixto.repository;

import com.empresa.crudmixto.entity.User;
import org.springframework.data.mongodb.repository.MongoRepository; // ¡CAMBIO CLAVE!
import java.util.Optional;

// Ahora extiende MongoRepository, y el ID debe ser String (típico de MongoDB)
public interface UserRepository extends MongoRepository<User, String> { 
    Optional<User> findByUsername(String username);
}