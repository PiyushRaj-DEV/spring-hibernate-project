package com.example.banking.dao;
import com.example.banking.entity.Account;
import java.util.List;

public interface AccountDAO {
    void saveAccount(Account account);
    Account getAccountByNumber(String accountNumber);
    List<Account> getAllAccounts();
    void updateAccount(Account account);
}
