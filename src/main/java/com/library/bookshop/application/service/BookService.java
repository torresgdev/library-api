package com.library.bookshop.application.service;


import com.library.bookshop.application.dto.BookRegisterDTO;
import com.library.bookshop.application.dto.BookResponseDTO;
import com.library.bookshop.application.dto.BookUpdateDTO;
import com.library.bookshop.domain.exception.BookAlreadyExistsException;
import com.library.bookshop.domain.exception.BookNotFoundException;
import com.library.bookshop.domain.model.Book;
import com.library.bookshop.infrastructure.persistance.BookRepository;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class BookService {


    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

        // create new book
    public BookResponseDTO newBook(BookRegisterDTO registerDTO) {
        if (bookRepository.existsByName(registerDTO.name())) {
            throw new BookAlreadyExistsException("Já existe um livro com esse nome registrado");
        }

        Book newBook = Book.from(registerDTO);
        Book savedBook = bookRepository.save(newBook);

        return new BookResponseDTO(savedBook);
    }

        // find all
    public List<BookResponseDTO> findAll() {
        List<Book> allBooks = bookRepository.findAll();

        if (allBooks.isEmpty()) {
            return Collections.emptyList();
        }

        return allBooks.stream()
                .map(BookResponseDTO::new)
                .collect(Collectors.toList());

    }

        // find by id
    public BookResponseDTO findById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Livro com ID: "+id+ "não existe"));

        return new BookResponseDTO(book);
    }


        //update book
    public BookResponseDTO updateBook(Long id, BookUpdateDTO updateDTO) {
        Book bookToUpdate = bookRepository.findById(id)
                .orElseThrow(()-> new BookNotFoundException("Livro com ID: "+id+" não existe"));

        updateDTO.name().ifPresent(bookToUpdate::setName);
        updateDTO.description().ifPresent(bookToUpdate::setDescription);
        updateDTO.category().ifPresent(bookToUpdate::setCategory);

        Book updatedBook = bookRepository.save(bookToUpdate);

        return new BookResponseDTO(updatedBook);


    }

        //delete book
    public void deleteBook(Long id) {
        if(!bookRepository.existsById(id)){
            throw new BookNotFoundException("Livro com ID :"+id+" não existe");
        }
        bookRepository.deleteById(id);
    }


}
