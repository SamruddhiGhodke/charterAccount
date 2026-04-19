package com.example.charterAccount.Controller;

import com.example.charterAccount.Entity.TransactionEntity;
import com.example.charterAccount.Repository.TransactionRepo;
import com.example.charterAccount.Service.RewardsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/rewards")
public class RewardsController {

    @Autowired
    private RewardsService service;

    @Autowired
    private TransactionRepo repository;

    @PostMapping("/transactions")
    public ResponseEntity<TransactionEntity> addTransaction(
            @RequestBody TransactionEntity transaction) {

        return ResponseEntity.ok(repository.save(transaction));
    }

    @GetMapping
    public Map<String, Map<String, Integer>> getRewards() {
        return service.getRewards();
    }
}
