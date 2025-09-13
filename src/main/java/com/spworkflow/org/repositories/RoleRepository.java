package com.spworkflow.org.repositories;

import com.spworkflow.org.entities.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Integer> {
    Optional<Role> findByCode(String code);

    List<Role> findAllByCodeIn(List<String> codes);

    Optional<Role> findByName(String name);
}
