package com.library.bookshop.application.dto;

import java.time.LocalDateTime;

public record BookResponseDTO(
        Long id,
        String name,
        String description,
        String category,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
