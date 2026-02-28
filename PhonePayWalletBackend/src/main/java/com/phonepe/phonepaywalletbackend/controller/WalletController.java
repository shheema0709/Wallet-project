package com.phonepe.phonepaywalletbackend.controller;

import com.phonepe.phonepaywalletbackend.dto.AddMoneyRequest;
import com.phonepe.phonepaywalletbackend.dto.SendMoneyRequest;
import com.phonepe.phonepaywalletbackend.dto.ApiResponse;
import com.phonepe.phonepaywalletbackend.dto.WalletResponse;
import com.phonepe.phonepaywalletbackend.service.WalletService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/wallet")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class WalletController {

    private final WalletService walletService;

    @GetMapping("/{upiId}")
    public ResponseEntity<ApiResponse> getWalletBalance(@PathVariable String upiId) {
        try {
            WalletResponse wallet = walletService.getWalletBalance(upiId);
            return ResponseEntity.ok(
                    new ApiResponse(true, "Wallet balance retrieved", wallet)
            );
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, e.getMessage()));
        }
    }

    @PostMapping("/add")
    public ResponseEntity<ApiResponse> addMoney(
            @Valid @RequestBody AddMoneyRequest request
    ) {
        try {
            WalletResponse wallet = walletService.addMoney(request);
            return ResponseEntity.ok(
                    new ApiResponse(true, "Money added successfully", wallet)
            );
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, e.getMessage()));
        }
    }

    @PostMapping("/send")
    public ResponseEntity<ApiResponse> sendMoney(
            @Valid @RequestBody SendMoneyRequest request
    ) {
        try {
            WalletResponse wallet = walletService.sendMoney(request);
            return ResponseEntity.ok(
                    new ApiResponse(true, "Money sent successfully", wallet)
            );
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(new ApiResponse(false, e.getMessage()));
        }
    }
}
