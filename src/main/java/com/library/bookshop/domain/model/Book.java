package com.library.bookshop.domain.model;

import com.library.bookshop.application.dto.BookRegisterDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false)
    private String description;

    @Column(nullable = false)
    private String category;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    void onUpdate() {updatedAt = LocalDateTime.now();}

    public Book(String name, String description, String category) {
        this.name = name;
        this.description = description;
        this.category = category;
    }

    public static Book from(BookRegisterDTO registerDTO) {
        Book book = new Book();
        book.setName(registerDTO.name());
        book.setDescription(registerDTO.description());
        book.setCategory(registerDTO.category());
        return book;
    }
}
