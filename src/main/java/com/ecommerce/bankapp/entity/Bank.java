package com.ecommerce.bankapp.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
public class Bank {

    @Id
    String IFSCCode;
    String bankName;
    String branch;
    String city;

    @OneToMany(mappedBy = "bank")
    List<Account> accounts;
}
