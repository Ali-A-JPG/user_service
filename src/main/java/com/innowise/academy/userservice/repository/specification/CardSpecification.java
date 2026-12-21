package com.innowise.academy.userservice.repository.specification;

import com.innowise.academy.userservice.model.PaymentCardEntity;
import org.springframework.data.jpa.domain.Specification;

public class CardSpecification {

    public static Specification<PaymentCardEntity> hasFirstName(String firstName) {
        return (root, criteriaQuery, criteriaBuilder) -> {
            if ( firstName == null || firstName.isEmpty()) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.like(root.get("user").get("name"), firstName);
        };
    }

    public static Specification<PaymentCardEntity> hasSurname ( String surname) {
        return( root, query, criteriaBuilder) -> {
            if (surname == null|| surname.isBlank()) {
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.equal(root.get("user").get("surname"), surname);
        };
    }

}
