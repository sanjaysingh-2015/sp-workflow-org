package com.spworkflow.org.repositories;

import com.spworkflow.org.entities.OrganizationMembership;
import com.spworkflow.org.entities.OrganizationPayment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface OrganizationPaymentRepository extends JpaRepository<OrganizationPayment, Integer>, JpaSpecificationExecutor<OrganizationPayment> {
}
