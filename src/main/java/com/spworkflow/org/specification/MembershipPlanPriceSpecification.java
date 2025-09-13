package com.spworkflow.org.specification;

import com.spworkflow.org.entities.MembershipPlan;
import com.spworkflow.org.entities.MembershipPlanPrice;
import com.spworkflow.org.entities.OrganizationMembership;
import com.spworkflow.org.enums.EnumStatus;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class MembershipPlanPriceSpecification {

    public static Specification<MembershipPlanPrice> withFilters(Map<String, String> filters) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            filters.forEach((key, value) -> {
                if (value != null && !value.isBlank()) {
                    switch (key) {
                        case "validFrom":
                            predicates.add(cb.greaterThanOrEqualTo(root.get("validFrom"),  LocalDate.parse(value.toLowerCase(), formatter)));
                            break;
                        case "status":
                            predicates.add(cb.equal(root.get("status"), EnumStatus.valueOf(value.toUpperCase())));
                            break;
                        case "validTo":
                            predicates.add(cb.lessThanOrEqualTo(root.get("validTo"),  LocalDate.parse(value.toLowerCase(), formatter)));
                            break;
                        case "membershipPlan":
                            Join<MembershipPlanPrice, MembershipPlan> msInnerJoin = root.join("membershipPlan");
                            predicates.add(cb.equal(cb.lower(msInnerJoin.get("code")), value.toLowerCase()));
                            break;
                    }
                }
            });

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}

