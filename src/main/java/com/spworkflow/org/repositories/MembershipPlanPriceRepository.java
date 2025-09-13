package com.spworkflow.org.repositories;

import com.spworkflow.org.entities.MembershipPlanPrice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface MembershipPlanPriceRepository extends JpaRepository<MembershipPlanPrice, Integer>, JpaSpecificationExecutor<MembershipPlanPrice> {
}
