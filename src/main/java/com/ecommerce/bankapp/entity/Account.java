package com.ecommerce.bankapp.entity;

import com.ecommerce.bankapp.entity.AccountType;
import com.ecommerce.bankapp.entity.RegisteredUser;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Account {

    @Id
    @Column(length = 10)
    private Long accountNumber; // 10-digit manual generation

    @Enumerated(EnumType.STRING)
    private AccountType accountType;

    private Double balance;

    @OneToOne
    @JoinColumn(name = "userId", nullable = false, unique = true)
    private RegisteredUser user;
}
