package com.innowise.academy.userservice.repository;

import com.innowise.academy.userservice.model.PaymentCardEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;
import java.time.Instant;
import java.util.List;

public interface CardRepository extends JpaRepository<PaymentCardEntity, Long>,
        JpaSpecificationExecutor<PaymentCardEntity> {
    List<PaymentCardEntity> findAllByUserId(Long userId);

    long countByUserId(Long userId);
    @Transactional
    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query(value = "UPDATE payment_cards SET active = :active, " +
            "updated_at = :updatedAt WHERE id = :id",
            nativeQuery = true)
    int updateActiveStatus(@Param("id") Long id,
                           @Param("active") boolean active,
                           @Param("updatedAt") Instant updatedAt);
}
