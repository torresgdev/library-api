package com.library.bookshop.infrastructure.controller;

import com.library.bookshop.application.dto.BookRegisterDTO;
import com.library.bookshop.application.dto.BookResponseDTO;
import com.library.bookshop.application.dto.BookUpdateDTO;
import com.library.bookshop.application.service.BookService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
@Tag(name = "Livros", description = "Endpoints para gerenciamento de livros")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService){
        this.bookService = bookService;
    }

    @PostMapping
    @Operation(summary = "Registra um novo livro", description = "Cria um novo livro na base de dados")
    public ResponseEntity<BookResponseDTO> registerBook(@RequestBody @Valid BookRegisterDTO registerDTO){
        BookResponseDTO response = bookService.newBook(registerDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "Listar todos os livros", description = "Retorna uma lista de todos os livros já registrados")
    public ResponseEntity<List<BookResponseDTO>> getAllBooks() {
        List<BookResponseDTO> books = bookService.findAll();
        return ResponseEntity.ok(books);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca livro por ID", description = "Retorna um livro específico pelo seu ID")
    public ResponseEntity<BookResponseDTO> getBookById(@PathVariable Long id) {
        BookResponseDTO book = bookService.findById(id);
        return  ResponseEntity.ok(book);
    }


    @PutMapping("/{id}")
    @Operation(summary = "Atualiza um livro", description = "Atualiza informações de um livro existente por ID")
    public ResponseEntity<BookResponseDTO> updateBook(@PathVariable Long id, @RequestBody BookUpdateDTO updateDTO){
        BookResponseDTO updatedBook = bookService.updateBook(id, updateDTO);
        return ResponseEntity.ok(updatedBook);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete um livro", description = "Deleta um livro com o ID fornecido")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id){
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }
}
