package com.taller.bookstore.mindupdannayjeronimo.repository;

import com.taller.bookstore.mindupdannayjeronimo.entity.enums.RoleName;
import com.taller.bookstore.mindupdannayjeronimo.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {

    Optional<Role> findByName(RoleName name);
}

