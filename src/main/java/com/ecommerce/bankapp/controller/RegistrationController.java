package com.ecommerce.bankapp.controller;

import com.ecommerce.bankapp.entity.RegisteredUser;
import com.ecommerce.bankapp.service.RegistrationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/bank")
public class RegistrationController {

    @Autowired
    RegistrationService registrationService;



    @GetMapping("/register")
    public String showRegistrationForm(){
        return "registration";
    }



    @PostMapping("/register")
    public String registerUser(@ModelAttribute RegisteredUser registerUser){
        registrationService.registerUser(registerUser);
        return "redirect:/bank/login";
    }






//    @PostMapping("/register")
//    public ResponseEntity<String> registerUser(@ModelAttribute RegisteredUser registerUser){
//        registrationService.registerUser(registerUser);
//        return ResponseEntity.ok().body("registration sucessfull");
//
//    }


}
