package com.banking.accountservice;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "accounts", uniqueConstraints = @UniqueConstraint(columnNames = "accountNumber"))
public class AccountEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @NotNull @Column(nullable = false) private Long userId;
    @NotBlank @Column(nullable = false, unique = true) private String accountNumber;
    @NotBlank @Column(nullable = false) private String accountType;
    @NotNull @DecimalMin("0.00") @Column(nullable = false, precision = 19, scale = 2) private BigDecimal balance = BigDecimal.ZERO;
    @Column(nullable = false) private String status = "ACTIVE";
    @Column(nullable = false, updatable = false) private Instant createdAt = Instant.now();
    protected AccountEntity() {}
    public AccountEntity(Long userId, String accountNumber, String accountType, BigDecimal balance) {
        this.userId=userId; this.accountNumber=accountNumber; this.accountType=accountType; this.balance=balance;
    }
    public Long getId(){return id;} public Long getUserId(){return userId;} public void setUserId(Long v){userId=v;}
    public String getAccountNumber(){return accountNumber;} public void setAccountNumber(String v){accountNumber=v;}
    public String getAccountType(){return accountType;} public void setAccountType(String v){accountType=v;}
    public BigDecimal getBalance(){return balance;} public void setBalance(BigDecimal v){balance=v;}
    public String getStatus(){return status;} public void setStatus(String v){status=v;}
    public Instant getCreatedAt(){return createdAt;}
}