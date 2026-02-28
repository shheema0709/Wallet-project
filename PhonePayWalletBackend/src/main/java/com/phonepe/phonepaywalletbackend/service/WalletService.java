package com.phonepe.phonepaywalletbackend.service;

import com.phonepe.phonepaywalletbackend.dto.AddMoneyRequest;
import com.phonepe.phonepaywalletbackend.dto.SendMoneyRequest;
import com.phonepe.phonepaywalletbackend.dto.WalletResponse;
import com.phonepe.phonepaywalletbackend.entity.Transaction;
import com.phonepe.phonepaywalletbackend.entity.User;
import com.phonepe.phonepaywalletbackend.entity.Wallet;
import com.phonepe.phonepaywalletbackend.repository.TransactionRepository;
import com.phonepe.phonepaywalletbackend.repository.UserRepository;
import com.phonepe.phonepaywalletbackend.repository.WalletRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class WalletService {

    private final WalletRepository walletRepository;
    private final UserRepository userRepository;
    private final TransactionRepository transactionRepository;

    // ✅ Get Balance
    public WalletResponse getWalletBalance(String upiId) {

        User user = userRepository.findByUpiId(upiId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Wallet wallet = walletRepository.findByUserId(user.getId())
                .orElseThrow(() -> new RuntimeException("Wallet not found"));

        return new WalletResponse(
                wallet.getId(),
                user.getUpiId(),
                wallet.getBalance()
        );
    }

    // ✅ Add Money
    @Transactional
    public WalletResponse addMoney(AddMoneyRequest request) {

        User user = userRepository.findByUpiId(request.getUpiId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Wallet wallet = walletRepository.findByUserId(user.getId())
                .orElseThrow(() -> new RuntimeException("Wallet not found"));

        if (request.getAmount().compareTo(BigDecimal.ONE) < 0) {
            throw new RuntimeException("Amount must be at least 1");
        }

        wallet.setBalance(wallet.getBalance().add(request.getAmount()));
        walletRepository.save(wallet);

        // Save Transaction
        Transaction tx = new Transaction();
        tx.setSenderUpi("BANK");
        tx.setReceiverUpi(user.getUpiId());
        tx.setAmount(request.getAmount());
        tx.setDate(LocalDateTime.now());
        tx.setStatus(Transaction.TransactionStatus.SUCCESS);

        transactionRepository.save(tx);

        return new WalletResponse(
                wallet.getId(),
                user.getUpiId(),
                wallet.getBalance()
        );
    }

    // ✅ Send Money with PIN Verification 🔐
    @Transactional
    public WalletResponse sendMoney(SendMoneyRequest request) {

        User sender = userRepository.findByUpiId(request.getSenderUpi())
                .orElseThrow(() -> new RuntimeException("Sender not found"));

        // 🔐 PIN Verification
        if (!sender.getPin().equals(request.getPin())) {
            throw new RuntimeException("Invalid PIN");
        }

        Wallet senderWallet = walletRepository.findByUserId(sender.getId())
                .orElseThrow(() -> new RuntimeException("Sender wallet not found"));

        User receiver = userRepository.findByUpiId(request.getReceiverUpi())
                .orElseThrow(() -> new RuntimeException("Receiver not found"));

        Wallet receiverWallet = walletRepository.findByUserId(receiver.getId())
                .orElseThrow(() -> new RuntimeException("Receiver wallet not found"));

        if (request.getAmount().compareTo(BigDecimal.ONE) < 0) {
            throw new RuntimeException("Amount must be at least 1");
        }

        if (senderWallet.getBalance().compareTo(request.getAmount()) < 0) {
            throw new RuntimeException("Insufficient balance");
        }

        // Transfer
        senderWallet.setBalance(senderWallet.getBalance().subtract(request.getAmount()));
        receiverWallet.setBalance(receiverWallet.getBalance().add(request.getAmount()));

        walletRepository.save(senderWallet);
        walletRepository.save(receiverWallet);

        // Save Transaction
        Transaction tx = new Transaction();
        tx.setSenderUpi(sender.getUpiId());
        tx.setReceiverUpi(receiver.getUpiId());
        tx.setAmount(request.getAmount());
        tx.setDate(LocalDateTime.now());
        tx.setStatus(Transaction.TransactionStatus.SUCCESS);

        transactionRepository.save(tx);

        return new WalletResponse(
                senderWallet.getId(),
                sender.getUpiId(),
                senderWallet.getBalance()
        );
    }
}