package com.phonepe.phonepaywalletbackend.dto;

import com.phonepe.phonepaywalletbackend.entity.Transaction.TransactionStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TransactionResponse {

    private Long transactionId;
    private String senderUpi;
    private String receiverUpi;
    private BigDecimal amount;
    private LocalDateTime date;
    private TransactionStatus status;

    // REQUIRED constructor (THIS FIXES ERROR)
    public TransactionResponse(
            Long transactionId,
            String senderUpi,
            String receiverUpi,
            BigDecimal amount,
            LocalDateTime date,
            TransactionStatus status
    ) {
        this.transactionId = transactionId;
        this.senderUpi = senderUpi;
        this.receiverUpi = receiverUpi;
        this.amount = amount;
        this.date = date;
        this.status = status;
    }

    // ===== Getters =====

    public Long getTransactionId() {
        return transactionId;
    }

    public String getSenderUpi() {
        return senderUpi;
    }

    public String getReceiverUpi() {
        return receiverUpi;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public TransactionStatus getStatus() {
        return status;
    }
}
