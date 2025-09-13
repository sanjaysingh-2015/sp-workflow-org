package com.spworkflow.org.repositories;

import com.spworkflow.org.entities.Organization;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;
import java.util.Optional;

public interface OrganizationRepository extends JpaRepository<Organization, Integer>, JpaSpecificationExecutor<Organization> {
    Optional<Organization> findByCode(String code);

    List<Organization> findAllByCodeIn(List<String> codes);

    Optional<Organization> findByName(String name);

    Boolean existsByName(String name);
}
