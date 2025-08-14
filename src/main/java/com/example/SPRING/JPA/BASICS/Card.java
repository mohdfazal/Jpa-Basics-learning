package com.example.SPRING.JPA.BASICS;

import jakarta.persistence.*;

import java.time.LocalDate; // correct import for date

@Entity
@Table(name = "card_info")
public class Card {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int cardNo;

    LocalDate expiryDate; // correct type for date

    @Enumerated(EnumType.STRING) // store enum name as string in DB
    Stutus stutus;
    @OneToOne
    User user;
}
