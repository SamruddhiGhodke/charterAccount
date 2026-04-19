package com.example.charterAccount.Service;

import com.example.charterAccount.Entity.TransactionEntity;
import com.example.charterAccount.Repository.TransactionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class RewardsService {

    @Autowired
    private TransactionRepo repository;

    public Map<String, Map<String, Integer>> getRewards() {

        List<TransactionEntity> transactions = repository.findAll();

        return transactions.stream()
                .collect(Collectors.groupingBy(
                        TransactionEntity::getCustomerId,
                        Collectors.collectingAndThen(
                                Collectors.toList(),
                                list -> calculateMonthlyRewards(list)
                        )
                ));
    }

    private Map<String, Integer> calculateMonthlyRewards(List<TransactionEntity> transactions) {

        Map<String, Integer> monthlyPoints = new HashMap<>();

        for (TransactionEntity t : transactions) {

            int points = calculatePoints(t.getAmount());
            String month = t.getDate().getMonth().toString();

            monthlyPoints.put(month,
                    monthlyPoints.getOrDefault(month, 0) + points);

            monthlyPoints.put("TOTAL",
                    monthlyPoints.getOrDefault("TOTAL", 0) + points);
        }

        return monthlyPoints;
    }

    private int calculatePoints(double amount) {

        if (amount <= 50) return 0;

        if (amount <= 100)
            return (int) (amount - 50);

        return (int) ((amount - 100) * 2 + 50);
    }


}
