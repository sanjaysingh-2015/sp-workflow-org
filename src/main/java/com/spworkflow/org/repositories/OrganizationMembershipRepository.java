package com.spworkflow.org.repositories;

import com.spworkflow.org.entities.MembershipPlanPrice;
import com.spworkflow.org.entities.OrganizationMembership;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface OrganizationMembershipRepository extends JpaRepository<OrganizationMembership, Integer>, JpaSpecificationExecutor<OrganizationMembership> {
}
