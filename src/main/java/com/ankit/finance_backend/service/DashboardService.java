package com.ankit.finance_backend.service;

import com.ankit.finance_backend.repository.RecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.ankit.finance_backend.entity.Record;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final RecordRepository recordRepository;

    public Map<String, Object> getSummary() {
        List<Record> records = recordRepository.findAll();

        double income = records.stream()
                .filter(r -> r.getType().equals("INCOME"))
                .mapToDouble(Record::getAmount)
                .sum();

        double expense = records.stream()
                .filter(r -> r.getType().equals("EXPENSE"))
                .mapToDouble(Record::getAmount)
                .sum();

        Map<String, Double> categoryTotals = records.stream()
                .collect(Collectors.groupingBy(
                        Record::getCategory,
                        Collectors.summingDouble(Record::getAmount)
                ));

        Map<String, Object> res = new HashMap<>();
        res.put("totalIncome", income);
        res.put("totalExpense", expense);
        res.put("netBalance", income - expense);
        res.put("categoryTotals", categoryTotals);

        return res;
    }
}
