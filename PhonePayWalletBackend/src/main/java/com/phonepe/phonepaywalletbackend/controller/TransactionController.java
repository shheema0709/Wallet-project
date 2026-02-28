package com.phonepe.phonepaywalletbackend.controller;

import com.phonepe.phonepaywalletbackend.entity.Transaction;
import com.phonepe.phonepaywalletbackend.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class TransactionController {

    private final TransactionService service;

    @GetMapping("/{upi}")
    public List<Transaction> history(@PathVariable String upi) {
        return service.history(upi);
    }
}