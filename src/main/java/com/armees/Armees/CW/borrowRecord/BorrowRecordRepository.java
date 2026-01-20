package com.armees.Armees.CW.borrowRecord;

import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface BorrowRecordRepository extends JpaRepository<BorrowRecord, Long> {
    List<BorrowRecord> findByStudentId(Long studentId);
    List<BorrowRecord> findByReturnDateBeforeAndReturnedFalse(LocalDate now);
}
