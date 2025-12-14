package com.ecommerce.bankapp.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TransferRequest {

    private Long fromAccount;
    private Long toAccount;
    private String password;
    double amount;

}
