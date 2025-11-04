package com.example.banking.service;
import com.example.banking.entity.Account;
import java.math.BigDecimal;
import java.util.List;

public interface BankingService {
    void createAccount(Account account);
    void transferMoney(String from, String to, BigDecimal amount, String desc);
    List<Account> getAllAccounts();
}
