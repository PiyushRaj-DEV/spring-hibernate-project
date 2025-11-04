package com.example.banking;
import com.example.banking.config.AppConfig;
import com.example.banking.entity.Account;
import com.example.banking.service.BankingService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import java.math.BigDecimal;

public class MainApp {
    public static void main(String[] args) {
        ApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
        BankingService service = ctx.getBean(BankingService.class);
        
        Account acc1 = new Account("ACC001", "Rajesh", new BigDecimal("50000"), "SAVINGS");
        Account acc2 = new Account("ACC002", "Priya", new BigDecimal("75000"), "SAVINGS");
        
        service.createAccount(acc1);
        service.createAccount(acc2);
        
        service.transferMoney("ACC001", "ACC002", new BigDecimal("5000"), "Payment");
        
        System.out.println("Part C: Transaction Management - Completed");
    }
}
