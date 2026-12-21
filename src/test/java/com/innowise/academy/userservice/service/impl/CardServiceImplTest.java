package com.innowise.academy.userservice.service.impl;


import com.innowise.academy.userservice.exception.ResourceNotFoundException;
import com.innowise.academy.userservice.model.PaymentCardEntity;
import com.innowise.academy.userservice.model.UserEntity;
import com.innowise.academy.userservice.repository.CardRepository;
import com.innowise.academy.userservice.repository.UserRepository;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CardServiceImplTest {
    @Mock
    private CardRepository cardRepository;
    @Mock
    private UserRepository userRepository;
    @Mock
    private UserEntity user;
    @Mock
    private PaymentCardEntity card;
    @InjectMocks
    private CardServiceImpl cardService;
    @Test
    void shouldCreateCardWhenUserHasFourCards(){
        when(userRepository.findLockedById(1L)).thenReturn(Optional.of(user));
        when(user.getId()).thenReturn(1L);
        when(cardRepository.countByUserId(1L)).thenReturn(4L);
        when(user.addCard("Test-01", "Test Holder", LocalDate.of(2030, 12, 31))).thenReturn(card);
        when(cardRepository.save(card)).thenReturn(card);
        PaymentCardEntity result = cardService.createCard(1L, "Test-01", "Test Holder", LocalDate.of(2030, 12, 31));
        assertSame(card, result);
        verify(cardRepository).save(card);

    }

    @Test
    void shouldRejectCardCreationWhenUserHasFiveCards(){
        when(userRepository.findLockedById(1L)).thenReturn(Optional.of(user));
        when(user.getId()).thenReturn(1L);
        when(cardRepository.countByUserId(1L)).thenReturn(5L);
        assertThrows(IllegalStateException.class, ()->cardService.createCard(1L, "Test-02", "Test Holder", LocalDate.of(2030, 12, 31)));
        verify(cardRepository,never()).save(any(PaymentCardEntity.class));
    }
    @Test
    void shouldRejectCardCreationWhenUserDoesNotExist(){
        when(userRepository.findLockedById(1L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class,() -> cardService.createCard(1L, "Test-03", "Test Holder", LocalDate.of(2030, 12, 31)));
        verify(cardRepository, never()).save(any(PaymentCardEntity.class));
    }
}
