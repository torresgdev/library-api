package com.library.bookshop.application.service;


import com.library.bookshop.application.dto.BookRegisterDTO;
import com.library.bookshop.application.dto.BookResponseDTO;
import com.library.bookshop.domain.exception.BookAlreadyExistsException;
import com.library.bookshop.domain.model.Book;
import com.library.bookshop.infrastructure.persistance.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookService {


    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public BookResponseDTO newBook(BookRegisterDTO registerDTO) {
        if (bookRepository.existsByName(registerDTO.name())) {
            throw new BookAlreadyExistsException("Já existe um livro com esse nome registrado");
        }

        Book registerBook = new Book(
                registerDTO.name(),
                registerDTO.description(),
                registerDTO.category()
        );

        Book savedBook = bookRepository.save(registerBook);

        return new BookResponseDTO(
                savedBook.getId(),
                savedBook.getName(),
                savedBook.getDescription(),
                savedBook.getCategory(),
                savedBook.getCreatedAt(),
                savedBook.getUpdatedAt()
        );
    }
}
