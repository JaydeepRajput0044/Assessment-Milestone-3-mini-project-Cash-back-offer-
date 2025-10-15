package com.legion.cashback.web;

import com.legion.cashback.model.Coupon;
import com.legion.cashback.model.Customer;
import com.legion.cashback.service.AuthService;
import com.legion.cashback.service.CashbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import javax.servlet.http.HttpSession;
import java.math.BigDecimal;

@Controller
public class CashbackController {
    @Autowired
    private AuthService authService;

    @Autowired
    private CashbackService cashbackService;

    @GetMapping("/claim")
    public String claimForm(HttpSession session, Model model) {
        String custId = (String) session.getAttribute("custId");
        if (custId == null) return "redirect:/login";

        Customer c = authService.getCustomer(custId);
        model.addAttribute("custId", custId);
        model.addAttribute("balance", c.getBalance());
        return "claim";
    }

    @PostMapping("/claim")
    public String doClaim(@RequestParam String couponCode, HttpSession session, Model model) {
        String custId = (String) session.getAttribute("custId");
        if (custId == null) return "redirect:/login";

        Customer c = authService.getCustomer(custId);
        model.addAttribute("custId", custId);
        model.addAttribute("balance", c.getBalance());

        if (couponCode == null || couponCode.trim().isEmpty()) {
            model.addAttribute("error", "Coupon Code is mandatory.");
            return "claim";
        }

        // find coupon (case-insensitive)
        Coupon coupon = cashbackService.findCoupon(couponCode);
        if (coupon == null) {
            model.addAttribute("error", "Invalid Coupon Code.");
            return "claim";
        }

        BigDecimal cashback = cashbackService.applyCashback(c, coupon);
        model.addAttribute("success",
            String.format("Coupon '%s' applied. Offer: %d%%. Cashback: %s. New Balance: %s",
                coupon.getCode(), coupon.getPercentage(),
                cashback.toPlainString(), c.getBalance().toPlainString()));
        model.addAttribute("balance", c.getBalance());
        model.addAttribute("cashbackAmount", cashback);
        model.addAttribute("coupon", coupon);

        return "result";
    }
}

