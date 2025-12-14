package com.ecommerce.bankapp.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddMoneyRequest {

    private Long accountNumber;
    private Double amount;
    private String password;
}
