package com.innowise.academy.userservice.repository;


import com.innowise.academy.userservice.model.UserEntity;
import com.innowise.academy.userservice.repository.specification.UserSpecification;
import jakarta.persistence.EntityManager;
import java.time.LocalDate;
import java.time.Instant;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
@ActiveProfiles("test")
@Transactional
class UserRepositoryIntegrationTest {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EntityManager entityManager;

    @Test
    void shouldCreateAndRetrieveUser() {
        UserEntity user = new UserEntity("Max", "Test", LocalDate.of(2000, 1, 1), "Max.test@example.invalid");

        userRepository.saveAndFlush(user);
        assertNotNull( user.getId());

        entityManager.clear();

        UserEntity result = userRepository.findById(user.getId())
                .orElseThrow();

        assertEquals("Max", result.getName());
        assertEquals("Test", result.getSurname());
        assertTrue(result.isActive());
    }

    @Test
    void shouldFilterUsersWithPagination() {
        userRepository.save(new UserEntity("Max", "Test", LocalDate.of(2000, 1, 1), "Max.test@example.invalid"));
        userRepository.save(new UserEntity("Max", "Test", LocalDate.of(2000, 1, 1), "Max.test@example.invalid"));
        userRepository.save(new UserEntity("Anna", "Test", LocalDate.of(2000, 1, 1), "Anna.test@example.invalid"));

        Page<UserEntity> result = userRepository.findAll(
                UserSpecification.hasFirstName("Max")
                        .and(UserSpecification.hasSurname("Test")),
                PageRequest.of(0, 1, Sort.by("id")));

        assertEquals(2L, result.getTotalElements());
        assertEquals(2, result.getTotalPages());
        assertEquals(1, result.getContent().size());
        assertEquals("Max", result.getContent().get(0).getName());
    }

    @Test
    void shouldDeactivateAndActivateUser() {
        UserEntity user = userRepository.saveAndFlush(
                new UserEntity("Max", "Test", LocalDate.of(2000, 1, 1), "Max.test@example.invalid"));

        userRepository.updateActiveStatus(user.getId(), false, Instant.now());

        UserEntity deactivated = userRepository.findById(user.getId())
                .orElseThrow();

        assertFalse(deactivated.isActive());

        userRepository.updateActiveStatus(user.getId(), true, Instant.now());

        UserEntity activated = userRepository.findById(user.getId())
                .orElseThrow();

        assertTrue(activated.isActive());
    }
}