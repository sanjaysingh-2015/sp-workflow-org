package com.spworkflow.org.specification;

import com.spworkflow.org.entities.MembershipPlan;
import com.spworkflow.org.entities.Organization;
import com.spworkflow.org.entities.OrganizationMembership;
import com.spworkflow.org.entities.OrganizationPayment;
import com.spworkflow.org.enums.EnumStatus;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class OrganizationSpecification {

    public static Specification<Organization> withFilters(Map<String, String> filters) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            filters.forEach((key, value) -> {
                if (value != null && !value.isBlank()) {
                    switch (key) {
                        case "code":
                            predicates.add(cb.like(cb.lower(root.get("code")), "%" + value.toLowerCase() + "%"));
                            break;
                        case "name":
                            predicates.add(cb.like(cb.lower(root.get("name")), "%" + value.toLowerCase() + "%"));
                            break;
                        case "status":
                            predicates.add(cb.equal(root.get("status"), EnumStatus.valueOf(value.toUpperCase())));
                            break;
                        case "activeOn":
                            predicates.add(cb.greaterThanOrEqualTo(root.get("activeOn"),  LocalDate.parse(value.toLowerCase(), formatter)));
                            break;
                        case "expiringOn":
                            predicates.add(cb.lessThanOrEqualTo(root.get("activeOn"),  LocalDate.parse(value.toLowerCase(), formatter)));
                            break;
                    }
                }
            });

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}

