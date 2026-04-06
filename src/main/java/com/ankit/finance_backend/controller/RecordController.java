package com.ankit.finance_backend.controller;

import com.ankit.finance_backend.service.RecordService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.ankit.finance_backend.entity.Record;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/records")
@RequiredArgsConstructor
public class RecordController {

    private final RecordService recordService;

    @PostMapping
    public Record create(@RequestHeader("role") String role,
                         @Valid @RequestBody Record record) {

        if (!role.equals("ADMIN")) {
            throw new RuntimeException("Only ADMIN can create records");
        }

        return recordService.create(record);
    }

    @GetMapping
    public List<Record> getAll(@RequestHeader("role") String role) {

        if (role.equals("VIEWER") || role.equals("ANALYST") || role.equals("ADMIN")) {
            return recordService.getAll();
        }

        throw new RuntimeException("Access Denied");
    }

    @PutMapping("/{id}")
    public Record update(@RequestHeader("role") String role,
                         @PathVariable Long id,
                         @RequestBody Record record) {

        if (!role.equals("ADMIN")) {
            throw new RuntimeException("Only ADMIN can update records");
        }

        return recordService.update(id, record);
    }

    @DeleteMapping("/{id}")
    public String delete(@RequestHeader("role") String role,
                         @PathVariable Long id) {

        if (!role.equals("ADMIN")) {
            throw new RuntimeException("Only ADMIN can delete records");
        }

        recordService.delete(id);
        return "Record deleted successfully";
    }

    @GetMapping("/filter")
    public List<Record> filter(
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) LocalDate startDate,
            @RequestParam(required = false) LocalDate endDate
    ) {
        return recordService.filter(type, category, startDate, endDate);
    }
}