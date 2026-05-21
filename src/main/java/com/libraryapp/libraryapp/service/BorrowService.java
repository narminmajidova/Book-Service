package com.libraryapp.libraryapp.service;

import com.libraryapp.libraryapp.client.UserClient;
import com.libraryapp.libraryapp.dto.UserDto;
import com.libraryapp.libraryapp.model.BookCopy;
import com.libraryapp.libraryapp.model.BorrowRecord;
import com.libraryapp.libraryapp.repository.BookCopyRepository;
import com.libraryapp.libraryapp.repository.BorrowRecordRepository;
import com.libraryapp.libraryapp.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class BorrowService {

    private final BorrowRecordRepository borrowRepository;
    private final BookCopyRepository bookCopyRepository;
    private final UserClient userClient;

    @Transactional
    public BorrowRecord borrowBook(Long userId, Long bookCopyId) {

        // 1. USER CHECK
        UserDto user = userClient.getUserById(userId);
        if (user == null) {
            throw new ResourceNotFoundException("User not found: " + userId);
        }

        // 2. CAN BORROW CHECK ← əvvəl yox idi!
        Boolean canBorrow = userClient.canBorrow(userId);
        if (canBorrow == null || !canBorrow) {
            throw new RuntimeException("User is not eligible to borrow books");
        }

        // 3. BOOK COPY CHECK
        BookCopy bookCopy = bookCopyRepository.findById(bookCopyId)
                .orElseThrow(() -> new ResourceNotFoundException("Book copy not found: " + bookCopyId));

        if (!bookCopy.getAvailable()) {
            throw new RuntimeException("Book copy is not available");
        }

        // 4. BORROW RECORD CREATE
        BorrowRecord record = new BorrowRecord();
        record.setUserId(userId);
        record.setBookCopy(bookCopy);
        record.setBorrowDate(LocalDateTime.now());
        record.setDueDate(LocalDateTime.now().plusDays(14));
        record.setReturned(false);
        record.setIsLate(false);

        // 5. BOOK COPY STATUS UPDATE
        bookCopy.setAvailable(false);
        bookCopyRepository.save(bookCopy);

        return borrowRepository.save(record);
    }

    @Transactional
    public BorrowRecord returnBook(Long borrowRecordId) {

        BorrowRecord record = borrowRepository.findById(borrowRecordId)
                .orElseThrow(() -> new ResourceNotFoundException("Borrow record not found: " + borrowRecordId));

        if (record.getReturned()) {
            throw new RuntimeException("Book is already returned");
        }

        // Gecikib-gecikmədiyi yoxla
        boolean isLate = LocalDateTime.now().isAfter(record.getDueDate());
        record.setReturned(true);
        record.setIsLate(isLate);
        record.setReturnDate(LocalDateTime.now());

        // Kitabı yenidən əlçatan et
        BookCopy bookCopy = record.getBookCopy();
        bookCopy.setAvailable(true);
        bookCopyRepository.save(bookCopy);

        return borrowRepository.save(record);
    }
}