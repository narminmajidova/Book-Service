package com.libraryapp.libraryapp.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "book_copies")
public class BookCopy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "book_id")
    private Book book;

    @Column(name="is_available")
    private Boolean available;

    @Column(name = "copy_code", unique = true)
    private String copyCode;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CopyCondition condition = CopyCondition.GOOD;

    @OneToMany(mappedBy = "bookCopy", fetch = FetchType.LAZY)
    private List<BorrowRecord> borrowRecords = new ArrayList<>();
}
