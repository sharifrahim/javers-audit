package com.example.javersdemo.repository;

import com.example.javersdemo.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.javers.spring.annotation.JaversSpringDataAuditable;

import java.util.Optional;

@JaversSpringDataAuditable
public interface AccountRepository extends JpaRepository<Account, Long> {
    Optional<Account> findByEmail(String email);
}
