package com.spworkflow.org.repositories;

import com.spworkflow.org.entities.UserType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserTypeRepository extends JpaRepository<UserType, Integer> {
    Optional<UserType> findByCode(String code);
}
