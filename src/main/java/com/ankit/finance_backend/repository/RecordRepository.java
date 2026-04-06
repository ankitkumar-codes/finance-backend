package com.ankit.finance_backend.repository;

import com.ankit.finance_backend.entity.Record;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface RecordRepository extends JpaRepository<Record, Long> {

    List<Record> findByType(String type);

    List<Record> findByCategory(String category);

    List<Record> findByDateBetween(LocalDate start, LocalDate end);

}