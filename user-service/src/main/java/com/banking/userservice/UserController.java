package com.banking.userservice;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserRepository repository;
    public UserController(UserRepository repository) { this.repository = repository; }

    public record UserRequest(@NotBlank String fullName, @Email @NotBlank String email, String phone) {}

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserEntity create(@Valid @RequestBody UserRequest request) {
        if (repository.existsByEmail(request.email()))
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");
        return repository.save(new UserEntity(request.fullName(), request.email(), request.phone()));
    }

    @GetMapping public List<UserEntity> getAll() { return repository.findAll(); }

    @GetMapping("/{id}")
    public UserEntity getById(@PathVariable Long id) {
        return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
    }

    @PutMapping("/{id}")
    public UserEntity update(@PathVariable Long id, @Valid @RequestBody UserRequest request) {
        UserEntity user = getById(id);
        if (!user.getEmail().equals(request.email()) && repository.existsByEmail(request.email()))
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");
        user.setFullName(request.fullName()); user.setEmail(request.email()); user.setPhone(request.phone());
        return repository.save(user);
    }

    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) { repository.delete(getById(id)); }
}