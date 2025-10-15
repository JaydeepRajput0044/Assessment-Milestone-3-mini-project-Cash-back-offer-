package com.legion.cashback.web;

import com.legion.cashback.model.Customer;
import com.legion.cashback.service.AuthService;
import com.legion.cashback.service.CashbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;

@Controller
public class LoginController {
    @Autowired
    private AuthService authService;

    @GetMapping({"/", "/login"})
    public String loginForm(Model model) {
        return "login";
    }

    @PostMapping("/login")
    public String doLogin(@RequestParam String custId,
                          @RequestParam String password,
                          Model model,
                          HttpSession session) {
        if (custId == null || custId.trim().isEmpty() || password == null || password.trim().isEmpty()) {
            model.addAttribute("error", "Customer ID and Password are mandatory.");
            return "login";
        }

        AuthService.LoginResult res = authService.login(custId.trim(), password.trim());
        if (res == AuthService.LoginResult.SUCCESS) {
            session.setAttribute("custId", custId.trim());
            Customer customer = authService.getCustomer(custId.trim());
            model.addAttribute("balance", customer.getBalance());
            return "redirect:/claim";
        } else if (res == AuthService.LoginResult.INVALID_USER) {
            model.addAttribute("error", "Invalid Customer ID.");
            return "login";
        } else {
            model.addAttribute("error", "Invalid Password.");
            return "login";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}

