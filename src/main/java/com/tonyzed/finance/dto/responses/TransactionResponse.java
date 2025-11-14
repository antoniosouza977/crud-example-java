package com.tonyzed.finance.dto.responses;

import com.tonyzed.finance.TransactionType;
import com.tonyzed.finance.models.Transaction;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class TransactionResponse {

    public final Long id;
    public final BigDecimal value;
    public final TransactionType type;

    public TransactionResponse(Transaction transaction) {
        this.id = transaction.getId();
        this.value = transaction.getValue();
        this.type = transaction.getType();
    }
}
