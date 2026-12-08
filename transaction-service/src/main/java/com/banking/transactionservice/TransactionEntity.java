package com.banking.transactionservice;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "bank_transactions")
public class TransactionEntity {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @NotNull @Column(nullable=false) private Long accountId;
    @NotBlank @Column(nullable=false) private String transactionType;
    @NotNull @DecimalMin(value="0.01") @Column(nullable=false,precision=19,scale=2) private BigDecimal amount;
    private String description;
    @Column(nullable=false) private String status = "PENDING";
    @Column(nullable=false,updatable=false) private Instant createdAt = Instant.now();
    protected TransactionEntity(){}
    public TransactionEntity(Long accountId,String transactionType,BigDecimal amount,String description,String status){
        this.accountId=accountId;this.transactionType=transactionType;this.amount=amount;this.description=description;this.status=status;
    }
    public Long getId(){return id;} public Long getAccountId(){return accountId;} public void setAccountId(Long v){accountId=v;}
    public String getTransactionType(){return transactionType;} public void setTransactionType(String v){transactionType=v;}
    public BigDecimal getAmount(){return amount;} public void setAmount(BigDecimal v){amount=v;}
    public String getDescription(){return description;} public void setDescription(String v){description=v;}
    public String getStatus(){return status;} public void setStatus(String v){status=v;}
    public Instant getCreatedAt(){return createdAt;}
}