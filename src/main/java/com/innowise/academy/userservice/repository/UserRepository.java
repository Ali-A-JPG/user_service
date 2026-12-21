package com.innowise.academy.userservice.repository;

import com.innowise.academy.userservice.model.UserEntity;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;
import java.time.Instant;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity,Long>,JpaSpecificationExecutor<UserEntity> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<UserEntity> findLockedById(Long id);

    @Transactional
    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("UPDATE UserEntity u SET u.active = :active, " +
            "u.updatedAt = :updatedAt WHERE u.id = :id")
    int updateActiveStatus(@Param("id") Long id,
                           @Param("active") boolean active,
                           @Param("updatedAt") Instant updatedAt);
}
