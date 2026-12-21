package com.innowise.academy.userservice.service.impl;

import com.innowise.academy.userservice.exception.ResourceNotFoundException;
import com.innowise.academy.userservice.model.PaymentCardEntity;
import com.innowise.academy.userservice.model.UserEntity;
import com.innowise.academy.userservice.repository.CardRepository;
import com.innowise.academy.userservice.repository.UserRepository;
import com.innowise.academy.userservice.repository.specification.CardSpecification;
import com.innowise.academy.userservice.service.CardService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.Instant;
import java.time.LocalDate;

import java.util.List;

@Service
public class CardServiceImpl implements CardService {
    private static final int MAX_CARDS = 5;

    private final CardRepository cardRepository;
    private final UserRepository userRepository;

    public CardServiceImpl(CardRepository cardRepository, UserRepository userRepository) {
        this.cardRepository = cardRepository;
        this.userRepository = userRepository;
    }



    @Override
    public Page<PaymentCardEntity> getAllCards(String firstName, String surname, Pageable pageable) {
        Specification <PaymentCardEntity> specification = CardSpecification.hasFirstName(firstName).and(CardSpecification.hasSurname(surname));
    return cardRepository.findAll(specification, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public PaymentCardEntity getCardById(Long id){
        return cardRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Card not found with id: " + id));

    }

    @Override
    @Transactional(readOnly = true)
    public List<PaymentCardEntity> getCardsByUserId(Long userId){
        if(!userRepository.existsById(userId)){
            throw new ResourceNotFoundException("User not found with id: " + userId);
        }
        return cardRepository.findAllByUserId(userId);
    }

    @Override
    @Transactional
    public PaymentCardEntity createCard(Long userId, String number,
                                        String holder, LocalDate expirationDate) {
        UserEntity user = userRepository.findLockedById(userId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with id: " + userId));

        if (cardRepository.countByUserId(user.getId()) >= MAX_CARDS) {
            throw new IllegalStateException("A user cannot have more than 5 cards");
        }

        PaymentCardEntity card = user.addCard(number, holder, expirationDate);
        return cardRepository.save(card);
    }

    @Override
    @Transactional
    public PaymentCardEntity updateCard(Long id, String number,
                                        String holder, LocalDate expirationDate) {
        PaymentCardEntity card = getCardById(id);
        card.setNumber(number);
        card.setHolder(holder);
        card.setExpirationDate(expirationDate);
        return card;
    }

    @Override
    @Transactional
    public void updateActiveStatus(Long id, boolean active) {
        int affectedRows = cardRepository.updateActiveStatus(id, active, Instant.now());

        if (affectedRows == 0) {
            throw new ResourceNotFoundException("Card not found with id: " + id);
        }
    }
}
