package com.example.banking.entity;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "from_account_id")
    private Account fromAccount;
    
    @ManyToOne
    @JoinColumn(name = "to_account_id")
    private Account toAccount;
    
    @Column(name = "amount")
    private BigDecimal amount;
    
    @Column(name = "description")
    private String description;
    
    @Column(name = "transaction_date")
    private LocalDateTime transactionDate;
    
    public Transaction() {}
    // Add all getters and setters
}
