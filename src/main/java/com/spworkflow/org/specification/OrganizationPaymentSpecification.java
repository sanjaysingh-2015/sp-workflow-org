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

public class OrganizationPaymentSpecification {

    public static Specification<OrganizationPayment> withFilters(Map<String, String> filters) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            filters.forEach((key, value) -> {
                if (value != null && !value.isBlank()) {
                    switch (key) {
                        case "paymentReferenceNumber":
                            predicates.add(cb.like(cb.lower(root.get("paymentReferenceNumber")), "%" + value.toLowerCase() + "%"));
                            break;
                        case "status":
                            predicates.add(cb.equal(root.get("status"), EnumStatus.valueOf(value.toUpperCase())));
                            break;
                        case "paymentDate":
                            predicates.add(cb.greaterThanOrEqualTo(root.get("paymentDate"),  LocalDate.parse(value.toLowerCase(), formatter)));
                            break;
                        case "organization":
                            Join<OrganizationPayment, Organization> innerJoin = root.join("organization");
                            predicates.add(cb.equal(cb.lower(innerJoin.get("code")), value.toLowerCase()));
                            break;
                        case "membershipPlan":
                            Join<OrganizationPayment, MembershipPlan> msInnerJoin = root.join("membershipPlan");
                            predicates.add(cb.equal(cb.lower(msInnerJoin.get("code")), value.toLowerCase()));
                            break;
                    }
                }
            });

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}

