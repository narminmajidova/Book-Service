package com.libraryapp.libraryapp.controller;

import com.libraryapp.libraryapp.model.BorrowRecord;
import com.libraryapp.libraryapp.service.BorrowService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/borrow")
@RequiredArgsConstructor
public class BorrowController {

    private final BorrowService borrowService;

        @PreAuthorize("hasAuthority('BOOK_BORROW')")
        @PostMapping
        public BorrowRecord borrow(
                @RequestParam Long bookCopyId,
                HttpServletRequest request) {

            Long userId = (Long) request.getAttribute("userId"); // JwtFilter-dən gəlir
            return borrowService.borrowBook(userId, bookCopyId);
        }
    }