package com.example.ChatApp.repository;

import com.example.ChatApp.model.Account;
import com.example.ChatApp.model.Status;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account,Long> {
    Optional<Account> findByUsername(String username);
    List<Account> findAllByStatus(Status status);
}
