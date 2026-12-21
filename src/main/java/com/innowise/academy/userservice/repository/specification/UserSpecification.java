package com.innowise.academy.userservice.repository.specification;

import com.innowise.academy.userservice.model.UserEntity;
import org.springframework.data.jpa.domain.Specification;

public class UserSpecification {
    public static Specification<UserEntity> hasFirstName(String firstName){
        return (root, query, criteriaBuilder) -> {
            if (firstName==null || firstName.isBlank()){
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.equal(root.get("name"), firstName);

        };

    }
    public static Specification<UserEntity> hasSurname (String surname){
        return (root, query, criteriaBuilder) ->{
            if (surname==null || surname.isBlank()){
                return criteriaBuilder.conjunction();
            }
            return criteriaBuilder.equal(root.get("surname"), surname);
        };
    }

}
