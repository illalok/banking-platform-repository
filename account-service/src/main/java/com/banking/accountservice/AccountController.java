package com.banking.accountservice;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {
    private final AccountRepository repository;
    public AccountController(AccountRepository repository){this.repository=repository;}
    public record AccountRequest(@NotNull Long userId, @NotBlank String accountNumber,
        @NotBlank String accountType, @NotNull @DecimalMin("0.00") BigDecimal balance) {}
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public AccountEntity create(@Valid @RequestBody AccountRequest r){
        if(repository.existsByAccountNumber(r.accountNumber())) throw new ResponseStatusException(HttpStatus.CONFLICT,"Account number already exists");
        return repository.save(new AccountEntity(r.userId(),r.accountNumber(),r.accountType(),r.balance()));
    }
    @GetMapping public List<AccountEntity> getAll(){return repository.findAll();}
    @GetMapping("/{id}") public AccountEntity getById(@PathVariable Long id){return repository.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Account not found"));}
    @PutMapping("/{id}") public AccountEntity update(@PathVariable Long id,@Valid @RequestBody AccountRequest r){
        AccountEntity a=getById(id);
        if(!a.getAccountNumber().equals(r.accountNumber()) && repository.existsByAccountNumber(r.accountNumber())) throw new ResponseStatusException(HttpStatus.CONFLICT,"Account number already exists");
        a.setUserId(r.userId());a.setAccountNumber(r.accountNumber());a.setAccountType(r.accountType());a.setBalance(r.balance());return repository.save(a);
    }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){repository.delete(getById(id));}
}