package com.spworkflow.org.specification;

import com.spworkflow.org.entities.MembershipPlan;
import com.spworkflow.org.enums.EnumStatus;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class MembershipPlanSpecification {

    public static Specification<MembershipPlan> withFilters(Map<String, String> filters) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            filters.forEach((key, value) -> {
                if (value != null && !value.isBlank()) {
                    switch (key) {
                        case "name":
                            predicates.add(cb.like(cb.lower(root.get("name")), "%" + value.toLowerCase() + "%"));
                            break;
                        case "status":
                            predicates.add(cb.equal(root.get("status"), EnumStatus.valueOf(value.toUpperCase())));
                            break;
                        case "code":
                            predicates.add(cb.like(cb.lower(root.get("code")), value.toLowerCase() + "%"));
                            break;
                    }
                }
            });

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}

