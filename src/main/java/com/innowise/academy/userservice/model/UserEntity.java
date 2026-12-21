package com.innowise.academy.userservice.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import java.time.LocalDate;
import jakarta.persistence.CascadeType;
import jakarta.persistence.OneToMany;
import java.util.ArrayList;
import java.util.List;


@Entity
@Table( name = "users")
public class UserEntity extends AuditableEntity {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column (name = "name", nullable = false, length = 100)
  private String name;

  @Column (name = "surname", nullable = false, length = 100)
    private String surname;

  @Column (name = "birth_date", nullable = false)
    private LocalDate birthDate;
  @Column( name = "email", nullable = false, length = 255)
    private String email;
  @Column (name = "active", nullable = false)
    private Boolean active = true;
  @OneToMany(
            mappedBy = "user",
            cascade = {
                    CascadeType.PERSIST,
                    CascadeType.MERGE,
                    CascadeType.REMOVE
            }
    )
  private List<PaymentCardEntity> cards = new ArrayList<>();

  protected UserEntity() {}

    public UserEntity(String name, String surname, LocalDate birthDate, String email) {
      this.name = name;
        this.surname = surname;
        this.birthDate = birthDate;
        this.email = email;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<PaymentCardEntity> getCards() {
        return List.copyOf(cards);
    }

    public PaymentCardEntity addCard(String number, String holder,
                                     LocalDate expirationDate) {
        PaymentCardEntity card = new PaymentCardEntity(
                this, number, holder, expirationDate);
        cards.add(card);
        return card;
    }

    public Long getId() {
    return id;
    }

    public String getName() {
        return name;
    }
    public String getSurname() {
      return surname;
    }
    public LocalDate getBirthDate() {
      return birthDate;
    }

    public boolean isActive() {
      return active;
    }

    public String getEmail() {
      return email;
    }
    public void setName(String name) {
      this.name = name;
    }

}
