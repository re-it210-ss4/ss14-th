package org.example.ss14th.controller;

import org.example.ss14th.service.BankingService;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class BankController {
    @Autowired
    private BankingService bankingService;

    @Autowired
    private SessionFactory sessionFactory;

    @GetMapping("/accounts")
    public String listAccounts(Model model) {
        model.addAttribute("accounts",
                sessionFactory.openSession().createQuery("from Account", org.example.ss14th.entity.Account.class).list());
        return "accounts";
    }

    @PostMapping("/transfer")
    public String handleTransfer(@RequestParam Long fromId, @RequestParam Long toId, @RequestParam double amount) {
        try {
            bankingService.transferMoney(fromId, toId, amount);
        } catch (Exception e) {
            return "redirect:/accounts?error=" + e.getMessage();
        }
        return "redirect:/accounts";
    }
}