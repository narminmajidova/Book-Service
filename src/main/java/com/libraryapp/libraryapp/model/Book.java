package com.libraryapp.libraryapp.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name="Books")
public class Book implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    private Long userId;

    @Column(name="title")
    private String title;

    @Column(name="year")
    private int year;

    @Column(name="genre")
    private String genre;

    @Column(name = "description")
    private String description;

    @OneToMany(mappedBy = "book")
    private List<BookCopy> copies;

    @Column(name = "isbn", length = 13)
    private String isbn;

    @Column(name = "total_copies", nullable = false)
    private int totalCopies = 0;

    @Column(name = "available_copies", nullable = false)
    private int availableCopies = 0;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id")
    @JsonBackReference
    private Author author;

    public Book(){ }

    public Book(String title, int year, Author author){
        this.title = title;
        this.year = year;
        this.author = author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }
}
