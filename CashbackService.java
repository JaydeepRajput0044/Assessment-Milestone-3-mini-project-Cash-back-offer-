package com.legion.cashback.service;

import com.legion.cashback.model.Coupon;
import com.legion.cashback.model.Customer;
import com.legion.cashback.repo.CouponRepository;
import com.legion.cashback.repo.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class CashbackService {
    @Autowired
    private CouponRepository couponRepo;

    @Autowired
    private CustomerRepository customerRepo;

    public Coupon findCoupon(String code) {
        if (code == null) return null;
        // treat code case-insensitively
        return couponRepo.findById(code.trim().toUpperCase()).orElse(null);
    }

    public BigDecimal applyCashback(Customer customer, Coupon coupon) {
        if (customer == null || coupon == null) return null;
        BigDecimal percent = BigDecimal.valueOf(coupon.getPercentage());
        BigDecimal cashback = customer.getBalance().multiply(percent).divide(BigDecimal.valueOf(100));
        BigDecimal newBalance = customer.getBalance().add(cashback);
        // persist new balance
        customer.setBalance(newBalance);
        customerRepo.save(customer);
        return cashback;
    }
}
