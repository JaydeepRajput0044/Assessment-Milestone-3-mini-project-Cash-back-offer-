package com.legion.cashback.service;

import com.legion.cashback.model.Customer;
import com.legion.cashback.repo.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    @Autowired
    private CustomerRepository customerRepo;

    public enum LoginResult { SUCCESS, INVALID_USER, INVALID_PASSWORD }

    public LoginResult login(String custId, String password) {
        return customerRepo.findById(custId)
                .map(c -> c.getPassword().equals(password) ? LoginResult.SUCCESS : LoginResult.INVALID_PASSWORD)
                .orElse(LoginResult.INVALID_USER);
    }

    public Customer getCustomer(String custId) {
        return customerRepo.findById(custId).orElse(null);
    }
}

