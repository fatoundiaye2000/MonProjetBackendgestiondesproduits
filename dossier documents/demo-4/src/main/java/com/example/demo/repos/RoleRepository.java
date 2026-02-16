package com.example.demo.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entities.Role;
import com.example.demo.entities.Role.RoleType;

public interface RoleRepository extends JpaRepository<Role, Long> {
    // Méthodes spécifiques au besoin
    Role findByType(RoleType type); // Exemple de méthode utile
}