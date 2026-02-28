package com.phonepe.phonepaywalletbackend.service;

import com.phonepe.phonepaywalletbackend.entity.Transaction;
import com.phonepe.phonepaywalletbackend.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;

//    public TransactionService(TransactionRepository transactionRepository) {
//        this.transactionRepository = transactionRepository;
//    }

    public Transaction create(String sender, String receiver, BigDecimal amount) {
        Transaction tx = new Transaction();
        tx.setSenderUpi(sender);
        tx.setReceiverUpi(receiver);
        tx.setAmount(amount);
        tx.setDate(LocalDateTime.now());
        tx.setStatus(Transaction.TransactionStatus.SUCCESS);
        return transactionRepository.save(tx);
    }

    public List<Transaction> history(String upi) {
        return transactionRepository
                .findBySenderUpiOrReceiverUpiOrderByDateDesc(upi, upi);
    }
}
