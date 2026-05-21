package com.libraryapp.libraryapp.repository;

import com.libraryapp.libraryapp.model.BorrowRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BorrowRecordRepository extends JpaRepository<BorrowRecord, Long> {
}