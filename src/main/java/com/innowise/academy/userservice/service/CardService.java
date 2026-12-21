package com.innowise.academy.userservice.service;

import com.innowise.academy.userservice.model.PaymentCardEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.time.LocalDate;
import java.util.List;

public interface CardService {
    PaymentCardEntity createCard(Long userId, String number,
                                 String holder, LocalDate expirationDate);

    PaymentCardEntity updateCard(Long id, String number,
                                 String holder, LocalDate expirationDate);
    Page<PaymentCardEntity> getAllCards(String firstName, String surname, Pageable pageable);
    PaymentCardEntity getCardById(Long id);
    List<PaymentCardEntity> getCardsByUserId(Long userId);
    void updateActiveStatus (Long id, boolean active);

}
