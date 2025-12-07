package com.ecommerce.bankapp.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long accountNumber;

    @ManyToOne
    @JoinColumn(name = "bank_ifsc_code")
    Bank bank;

    String accountType;
    String accountHolderName;
    String accountHolderAddress;
    Long accountHolderPhone;
}
