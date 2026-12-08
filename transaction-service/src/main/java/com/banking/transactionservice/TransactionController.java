package com.banking.transactionservice;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
    private final TransactionRepository repository;
    public TransactionController(TransactionRepository repository){this.repository=repository;}
    public record TransactionRequest(@NotNull Long accountId,@NotBlank String transactionType,
        @NotNull @DecimalMin("0.01") BigDecimal amount,String description,@NotBlank String status) {}
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public TransactionEntity create(@Valid @RequestBody TransactionRequest r){
        return repository.save(new TransactionEntity(r.accountId(),r.transactionType(),r.amount(),r.description(),r.status()));
    }
    @GetMapping public List<TransactionEntity> getAll(){return repository.findAll();}
    @GetMapping("/{id}") public TransactionEntity getById(@PathVariable Long id){return repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Transaction not found"));}
    @PutMapping("/{id}") public TransactionEntity update(@PathVariable Long id,@Valid @RequestBody TransactionRequest r){
        TransactionEntity t=getById(id);t.setAccountId(r.accountId());t.setTransactionType(r.transactionType());t.setAmount(r.amount());t.setDescription(r.description());t.setStatus(r.status());return repository.save(t);
    }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){repository.delete(getById(id));}
}