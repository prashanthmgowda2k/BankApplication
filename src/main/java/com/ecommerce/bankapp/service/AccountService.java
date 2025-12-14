package com.ecommerce.bankapp.service;

import com.ecommerce.bankapp.entity.Account;
import com.ecommerce.bankapp.entity.AccountType;
import com.ecommerce.bankapp.entity.RegisteredUser;
import com.ecommerce.bankapp.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    private Long generateAccountNumber() {
        return 1000000000L + (long)(Math.random() * 9000000000L);
    }

    private Long generateUniqueAccountNumber() {
        Long accNo;
        do {
            accNo = generateAccountNumber();
        } while (accountRepository.existsByAccountNumber(accNo));
        return accNo;
    }

    public Account createAccount(RegisteredUser user, AccountType type) {

        Account account = new Account();
        account.setAccountNumber(generateUniqueAccountNumber());
        account.setAccountType(type);
        account.setBalance(0.0);
        account.setUser(user);

        return accountRepository.save(account);
    }

    @Transactional
    public void transferMoney(Long fromAcc,
                              Long toAcc,
                              Double amount,
                              RegisteredUser user) {

        Account fromAccount = accountRepository
                .findByAccountNumber(fromAcc)
                .orElseThrow(() -> new RuntimeException("From account not found"));

        Account toAccount = accountRepository
                .findByAccountNumber(toAcc)
                .orElseThrow(() -> new RuntimeException("To account not found"));

        // Check ownership
        if (!fromAccount.getUser().getUserId().equals(user.getUserId())) {
            throw new RuntimeException("Unauthorized account access");
        }

        // Check balance
        if (fromAccount.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }
        if(amount<0){
            throw new RuntimeException(" invalid input");
        }

        fromAccount.setBalance(fromAccount.getBalance() - amount);
        toAccount.setBalance(toAccount.getBalance() + amount);

        accountRepository.save(fromAccount);
        accountRepository.save(toAccount);
    }

    @Transactional
    public void addMoney(Long accountNumber,
                         Double amount,
                         RegisteredUser user) {

        if (amount <= 0) {
            throw new RuntimeException("Amount must be greater than zero");
        }

        Account account = accountRepository
                .findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        // Check ownership
        if (!account.getUser().getUserId().equals(user.getUserId())) {
            throw new RuntimeException("Unauthorized account access");
        }

        account.setBalance(account.getBalance() + amount);
        accountRepository.save(account);
    }

    @Transactional
    public void withdraw(Long accountNumber, Double amount, RegisteredUser user) {

        if (amount <= 0) {
            throw new RuntimeException("Invalid withdrawal amount");
        }

        Account account = accountRepository
                .findByAccountNumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found"));


        if (!account.getUser().getUserId().equals(user.getUserId())) {
            throw new RuntimeException("Unauthorized access");
        }

        if (account.getBalance() < amount) {
            throw new RuntimeException("Insufficient balance");
        }

        account.setBalance(account.getBalance() - amount);
        accountRepository.save(account);
    }

    public Account checkBalance(Long accountNumber, RegisteredUser user) {

        Account account = accountRepository
                .findById(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        // Security check: account must belong to logged-in user
        if (!account.getUser().getUserId().equals(user.getUserId())) {
            throw new RuntimeException("Unauthorized access to account");
        }

        return account;
    }


}
