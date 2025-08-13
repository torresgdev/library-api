package com.library.bookshop.dto;

import java.time.LocalDateTime;

public record BookResponseDTO(
        Long id,
        String name,
        String description,
        String category,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
