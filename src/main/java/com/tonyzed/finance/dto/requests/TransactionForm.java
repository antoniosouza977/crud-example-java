package com.tonyzed.finance.dto.requests;

import com.tonyzed.finance.TransactionType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record TransactionForm(@NotNull @Positive Long value, @NotNull TransactionType type) {}
