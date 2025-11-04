package com.example.banking.dao;
import com.example.banking.entity.Account;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class AccountDAOImpl implements AccountDAO {
    @Autowired
    private SessionFactory sessionFactory;
    
    @Override
    public void saveAccount(Account account) {
        sessionFactory.getCurrentSession().persist(account);
    }
    
    @Override
    public Account getAccountByNumber(String accountNumber) {
        return sessionFactory.getCurrentSession()
            .createQuery("FROM Account WHERE accountNumber = :num", Account.class)
            .setParameter("num", accountNumber)
            .uniqueResult();
    }
    
    @Override
    public List<Account> getAllAccounts() {
        return sessionFactory.getCurrentSession()
            .createQuery("FROM Account", Account.class).list();
    }
    
    @Override
    public void updateAccount(Account account) {
        sessionFactory.getCurrentSession().merge(account);
    }
}
