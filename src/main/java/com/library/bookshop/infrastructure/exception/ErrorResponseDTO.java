package com.library.bookshop.infrastructure.exception;

public record ErrorResponseDTO(
   Integer status,
   String message
) {}
