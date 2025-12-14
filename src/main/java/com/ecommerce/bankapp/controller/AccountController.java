package com.ecommerce.bankapp.controller;


import com.ecommerce.bankapp.dto.AddMoneyRequest;
import com.ecommerce.bankapp.dto.TransferRequest;
import com.ecommerce.bankapp.dto.WithdrawRequest;
import com.ecommerce.bankapp.entity.Account;
import com.ecommerce.bankapp.entity.RegisteredUser;
import com.ecommerce.bankapp.service.AccountService;
import com.ecommerce.bankapp.service.RegistrationService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.ecommerce.bankapp.entity.AccountType;



@Controller
@RequestMapping("/bank/account")
public class AccountController {

    @Autowired
    AccountService accountService;

    @Autowired
    RegistrationService registrationService;

    @GetMapping("/create")
    public String showCreateAccountPage(HttpSession session) {

        if (session.getAttribute("loggedInUser") == null) {
            return "redirect:/bank/login";
        }

        return "createaccount"; // createaccount.html
    }

    @PostMapping("/create")
    public String createAccount(@RequestParam AccountType accountType, HttpSession session, Model model) {
        RegisteredUser user = (RegisteredUser) session.getAttribute("loggedInUser");

        if (user == null) {
            return "redirect:/bank/login";
        }

        accountService.createAccount(user, accountType);
        model.addAttribute("success", "Account created successfully");
        return "redirect:/bank/home";
    }

    @GetMapping("/transfer")
    public String showTrasfermoney(HttpSession session) {
        if (session.getAttribute("loggedInUser") == null) {
            return "redirect:/bank/login";
        }


        return "transfermoney";
    }

    @PostMapping("/transfer")
    public String transferMoney(HttpSession session, Model model, TransferRequest request) {

        RegisteredUser user = (RegisteredUser) session.getAttribute("loggedInUser");
        if (session.getAttribute("loggedInUser") == null) {
            return "redirect:/bank/login";
        }

        if (!registrationService.isPasswordValid(user, request.getPassword())) {
            model.addAttribute("error", "Invalid password");
            return "transfermoney";
        }

        try {
            accountService.transferMoney(
                    request.getFromAccount(),
                    request.getToAccount(),
                    request.getAmount(),
                    user
            );
            model.addAttribute("success", "Transfer successful");
            return "redirect:/bank/home";

        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            return "transfermoney";
        }
    }

    @GetMapping("/deposit")
    public String showAddMoney(HttpSession session) {
        if (session.getAttribute("loggedInUser") == null) {
            return "redirect:/bank/login";
        }

        return "addmoney";
    }

    @PostMapping("/deposit")
    public String addMoney(@ModelAttribute AddMoneyRequest request,
                           HttpSession session,
                           Model model) {

        RegisteredUser user =
                (RegisteredUser) session.getAttribute("loggedInUser");

        if (user == null) {
            return "redirect:/bank/login";
        }

        // Validate password
        if (!registrationService.isPasswordValid(user, request.getPassword())) {
            model.addAttribute("error", "Invalid password");
            return "addmoney";
        }

        try {
            accountService.addMoney(
                    request.getAccountNumber(),
                    request.getAmount(),
                    user
            );
            model.addAttribute("success", "Money added successfully");
            return "redirect:/bank/home";

        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            return "addmoney";
        }
    }

    @GetMapping("/withdraw")
    public String showWithdraw(HttpSession session) {
        if (session.getAttribute("loggedInUser") == null) {
            return "redirect:/bank/login";
        }
        return "withdraw";
    }

    @PostMapping("/withdraw")
    public String withdrawMoney(
            @ModelAttribute WithdrawRequest request,
            HttpSession session,
            Model model) {

        RegisteredUser user = (RegisteredUser) session.getAttribute("loggedInUser");

        if (user == null) {
            return "redirect:/bank/login";
        }

        // Password validation
        if (!registrationService.isPasswordValid(user, request.getPassword())) {
            model.addAttribute("error", "Invalid password");
            return "withdraw";
        }

        try {
            accountService.withdraw(
                    request.getAccountNumber(),
                    request.getAmount(),
                    user
            );
            model.addAttribute("success", "Amount withdrawn successfully");
            return "withdraw";

        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
            return "withdraw";
        }
    }

    @GetMapping("/balance")
    public String showCheckBalancePage(HttpSession session) {
        if (session.getAttribute("loggedInUser") == null) {
            return "redirect:/bank/login";
        }
        return "checkbalance";
    }

    // Handle balance check
    @PostMapping("/balance")
    public String checkBalance(@RequestParam Long accountNumber,
                               HttpSession session,
                               Model model) {

        RegisteredUser user =
                (RegisteredUser) session.getAttribute("loggedInUser");

        if (user == null) {
            return "redirect:/bank/login";
        }

        try {
            Account account =
                    accountService.checkBalance(accountNumber, user);

            model.addAttribute("balance", account.getBalance());

        } catch (RuntimeException e) {
            model.addAttribute("error", e.getMessage());
        }

        return "checkbalance";
    }
}




