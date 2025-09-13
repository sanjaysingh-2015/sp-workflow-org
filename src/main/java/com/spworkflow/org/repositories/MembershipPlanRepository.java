package com.spworkflow.org.repositories;

import com.spworkflow.org.entities.MembershipPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface MembershipPlanRepository  extends JpaRepository<MembershipPlan, Integer>, JpaSpecificationExecutor<MembershipPlan> {
}
