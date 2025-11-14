package com.tonyzed.finance.models;

import com.tonyzed.finance.TransactionType;
import com.tonyzed.finance.dto.requests.TransactionForm;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Locale;

@Data
@Entity
@Table(name = "transactions")
public class Transaction {

    @Id @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(nullable = false)
    private Long value;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private TransactionType type;

    @Column(nullable = false)
    private LocalDateTime created_at;

    @Column(nullable = false)
    private LocalDateTime updated_at;

    public Transaction() {}

    public Transaction(TransactionForm transactionForm) {
        this.value = transactionForm.value();
        this.type = transactionForm.type();
        this.created_at = LocalDateTime.now();
        this.updated_at = LocalDateTime.now();
    }

    public BigDecimal getValue() {
        return new BigDecimal(String.format(Locale.US, "%.2f", ((double)value/100)));
    }
}
