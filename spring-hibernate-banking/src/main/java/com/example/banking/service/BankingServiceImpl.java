package com.example.banking.service;
import com.example.banking.dao.AccountDAO;
import com.example.banking.entity.Account;
import com.example.banking.exception.InsufficientBalanceException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;

@Service
public class BankingServiceImpl implements BankingService {
    @Autowired
    private AccountDAO accountDAO;
    
    @Override
    @Transactional
    public void createAccount(Account account) {
        accountDAO.saveAccount(account);
    }
    
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void transferMoney(String from, String to, BigDecimal amount, String desc) {
        Account fromAcc = accountDAO.getAccountByNumber(from);
        Account toAcc = accountDAO.getAccountByNumber(to);
        
        if (fromAcc.getBalance().compareTo(amount) < 0) {
            throw new InsufficientBalanceException("Insufficient balance");
        }
        
        fromAcc.setBalance(fromAcc.getBalance().subtract(amount));
        toAcc.setBalance(toAcc.getBalance().add(amount));
        
        accountDAO.updateAccount(fromAcc);
        accountDAO.updateAccount(toAcc);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Account> getAllAccounts() {
        return accountDAO.getAllAccounts();
    }
}
