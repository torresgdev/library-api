package com.library.bookshop.application.dto;

import com.library.bookshop.domain.model.Book;

import java.time.LocalDateTime;

public record BookResponseDTO(
        Long id,
        String name,
        String description,
        String category,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public BookResponseDTO(Book book) {
        this(
                book.getId(),
                book.getName(),
                book.getDescription(),
                book.getCategory(),
                book.getCreatedAt(),
                book.getUpdatedAt()
        );
    }
}
