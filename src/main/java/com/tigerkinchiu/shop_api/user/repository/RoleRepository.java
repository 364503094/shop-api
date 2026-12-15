package com.tigerkinchiu.shop_api.user.repository;

import com.tigerkinchiu.shop_api.user.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByCode(String code);
}