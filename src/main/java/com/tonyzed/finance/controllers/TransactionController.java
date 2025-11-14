package com.tonyzed.finance.controllers;

import com.tonyzed.finance.dto.requests.TransactionForm;
import com.tonyzed.finance.dto.responses.TransactionResponse;
import com.tonyzed.finance.models.Transaction;
import com.tonyzed.finance.repositories.TransactionRepository;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private final TransactionRepository repository;

    public TransactionController(TransactionRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public Page<TransactionResponse> index(Pageable page) {
        return repository.findAll(page).map(TransactionResponse::new);
    }

    @PostMapping
    public ResponseEntity<TransactionResponse> store(@Valid @RequestBody TransactionForm transactionForm) {
        Transaction transaction = repository.save(new Transaction(transactionForm));
        return new ResponseEntity<>(new TransactionResponse(transaction), HttpStatus.CREATED);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<TransactionResponse> update(@Valid @RequestBody TransactionForm transactionForm, @PathVariable Long id) {
        return repository.findById(id)
                .map(transaction -> {
                    transaction.setType(transactionForm.type());
                    transaction.setValue(transactionForm.value());
                    repository.save(transaction);
                    return new ResponseEntity<>(new TransactionResponse(transaction), HttpStatus.OK);
                })
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return repository.findById(id)
                .map(transaction -> {
                    repository.delete(transaction);
                    return new ResponseEntity<Void>(HttpStatus.NO_CONTENT);
                })
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
}

