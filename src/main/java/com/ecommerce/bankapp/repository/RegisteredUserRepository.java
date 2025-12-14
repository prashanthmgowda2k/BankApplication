package com.ecommerce.bankapp.repository;

import com.ecommerce.bankapp.entity.RegisteredUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RegisteredUserRepository extends JpaRepository<RegisteredUser,Long> {

    Optional<RegisteredUser> findByEmail(String email);
}
