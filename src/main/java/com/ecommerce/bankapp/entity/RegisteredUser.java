package com.ecommerce.bankapp.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class RegisteredUser {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "userId")
    Long userId;

    @Column(name = "userName")
    String userName;

    @Column(name = "email")
    String email;

    @Column(name = "password")
    String password;

    @Column(name = "phoneNumber")
    Long phoneNumber;

}
