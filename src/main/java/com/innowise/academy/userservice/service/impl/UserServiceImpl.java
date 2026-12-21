package com.innowise.academy.userservice.service.impl;

import com.innowise.academy.userservice.exception.ResourceNotFoundException;
import com.innowise.academy.userservice.model.UserEntity;
import com.innowise.academy.userservice.repository.UserRepository;
import com.innowise.academy.userservice.repository.specification.UserSpecification;
import com.innowise.academy.userservice.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.Instant;
import java.time.LocalDate;



@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;

    }

    @Override
    public Page<UserEntity> getAllUsers(String firstName, String surname, Pageable pageable) {
        Specification<UserEntity> specification =
                UserSpecification.hasFirstName(firstName).and(UserSpecification.hasSurname(surname));
        return userRepository.findAll(specification, pageable);
    }

    @Override
    @Transactional
    public UserEntity createUser(String firstName, String surname,
                                 LocalDate birthDate, String email) {
        UserEntity user = new UserEntity(firstName, surname, birthDate, email);
        return userRepository.save(user);
    }

    @Override
    @Transactional
    public UserEntity updateUser(Long id, String firstName, String surname,
                                 LocalDate birthDate, String email) {
        UserEntity user = getUserById(id);
        user.setName(firstName);
        user.setSurname(surname);
        user.setBirthDate(birthDate);
        user.setEmail(email);
        return user;
    }

    @Override
    @Transactional
    public void updateActiveStatus(Long id, boolean active) {
        int affectedRows = userRepository.updateActiveStatus(id, active, Instant.now());

        if (affectedRows == 0) {
            throw new ResourceNotFoundException("User not found with id: " + id);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public UserEntity getUserById( Long Id){
        return userRepository.findById(Id).orElseThrow(()-> new ResourceNotFoundException("User not found with id: " + Id));
    }

}
