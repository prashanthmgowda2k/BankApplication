package com.ecommerce.bankapp.controller;


import jakarta.servlet.http.HttpSession;
import org.springframework.ui.Model;
import com.ecommerce.bankapp.dto.LoginRequest;
import com.ecommerce.bankapp.entity.RegisteredUser;
import com.ecommerce.bankapp.service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/bank")
public class LoginUserController {

    @Autowired
    RegistrationService registrationService;

    @GetMapping("/login")
    public String showLoginForm(){
        return "login";
    }

    @PostMapping("/login")
    public String processLogin(@ModelAttribute LoginRequest loginRequest, Model model, HttpSession session){


        RegisteredUser user = registrationService.validateUser(
                loginRequest.getEmail(),
                loginRequest.getPassword());

        if(user != null){
            session.setAttribute("loggedInUser", user);
            return "redirect:/bank/home";
        }
        model.addAttribute("error","Invalid username or password");
        return "login";


    }

}
