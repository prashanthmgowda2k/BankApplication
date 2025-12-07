package com.ecommerce.bankapp.service;

import com.ecommerce.bankapp.entity.Account;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface AccountService {

        Account createAccount(Account account);
        Account getAccount(Long accountNumber);
        List<Account> getAllAccounts();
        void deleteAccount(Long accountNumber);


}
