package com.ecommerce.bankapp.service;

import com.ecommerce.bankapp.entity.RegisteredUser;
import com.ecommerce.bankapp.repository.RegisteredUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RegistrationService {

    @Autowired
    RegisteredUserRepository registeredUserRepository;
//    public RegisteredUserRepository getRegisteredUserRepository() {
//        return registeredUserRepository;
//    }

    public void registerUser(RegisteredUser register){
        registeredUserRepository.save(register);
    }


    public RegisteredUser validateUser(String email, String password) {

        RegisteredUser user = registeredUserRepository.findByEmail(email).orElse(null);
        if(user != null && user.getPassword().equals(password)){
            return user;
        }
        System.out.println("Invalid username or password");
        return null;
    }



    public boolean isPasswordValid(RegisteredUser user, String rawPassword) {
        return user.getPassword().equals(rawPassword);
    }

}
