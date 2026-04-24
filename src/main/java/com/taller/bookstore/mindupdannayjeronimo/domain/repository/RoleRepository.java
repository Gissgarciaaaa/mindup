package com.taller.bookstore.mindupdannayjeronimo.domain.repository;

import com.taller.bookstore.mindupdannayjeronimo.domain.enums.RoleName;
import com.taller.bookstore.mindupdannayjeronimo.domain.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {

    Optional<Role> findByName(RoleName name);
}
