package com.ankit.finance_backend.service;

import com.ankit.finance_backend.repository.RecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.ankit.finance_backend.entity.Record;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RecordService {

    private final RecordRepository recordRepository;

    public Record create(Record record) {
        return recordRepository.save(record);
    }

    public List<Record> getAll() {
        return recordRepository.findAll();
    }

    public Record update(Long id, Record updatedRecord) {

        Record existing = recordRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Record not found"));

        existing.setAmount(updatedRecord.getAmount());
        existing.setType(updatedRecord.getType());
        existing.setCategory(updatedRecord.getCategory());
        existing.setDate(updatedRecord.getDate());
        existing.setNotes(updatedRecord.getNotes());

        return recordRepository.save(existing);
    }

    public void delete(Long id) {
        recordRepository.deleteById(id);
    }

    public List<Record> filter(String type, String category, LocalDate start, LocalDate end) {

        if (type != null) return recordRepository.findByType(type);

        if (category != null) return recordRepository.findByCategory(category);

        if (start != null && end != null) {
            return recordRepository.findByDateBetween(start, end);
        }

        return recordRepository.findAll();
    }
}