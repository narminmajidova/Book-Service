package com.libraryapp.libraryapp.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "borrow_records")
public class BorrowRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long userId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "book_copy_id", nullable = false)
    private BookCopy bookCopy;

    @Column(name="borrowDate", nullable = false)
    private LocalDateTime borrowDate;

    @Column(name="dueDate", nullable = false)
    private LocalDateTime dueDate;

    @Column(name="returnDate")
    private LocalDateTime returnDate;

    @Column(name="returned", nullable = false)
    private Boolean returned;

    @Column(name="isLate")
    private Boolean isLate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BorrowStatus status;

    @Column(nullable = false)
    private int extensionCount = 0;
}