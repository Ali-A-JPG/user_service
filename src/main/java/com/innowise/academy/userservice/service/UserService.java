package com.innowise.academy.userservice.service;

import com.innowise.academy.userservice.model.UserEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.time.LocalDate;

public interface UserService {

    UserEntity createUser(String firstName, String surname,
                          LocalDate birthDate, String email);

    UserEntity updateUser(Long id, String firstName, String surname,
                          LocalDate birthDate, String email);
    Page<UserEntity> getAllUsers(String firstName, String surname, Pageable pageable);
    UserEntity getUserById (Long id);
    void updateActiveStatus(Long id, boolean active);

}
