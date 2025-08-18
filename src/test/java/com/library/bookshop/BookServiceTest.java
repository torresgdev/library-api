package com.library.bookshop;


import com.library.bookshop.application.dto.BookRegisterDTO;
import com.library.bookshop.application.service.BookService;
import com.library.bookshop.domain.exception.BookAlreadyExistsException;
import com.library.bookshop.domain.model.Book;
import com.library.bookshop.infrastructure.persistance.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Testes unitários")
public class BookServiceTest {

    @Mock
    BookRepository repository;

    @InjectMocks
    BookService service;

    private BookRegisterDTO register;
    private Book book;

    @BeforeEach
    void setUp() {
        this.register = new BookRegisterDTO("O Guia da Galáxia", "Descrição", "Ficção Científica");
        this.book = Book.from(register);
        this.book.setId(1L);
    }

    @Test
    @DisplayName("Deve criar um livro com sucesso")
    void shouldCreateBook_Success() {

        given(repository.existsByName(register.name())).willReturn(false);
        given(repository.save(any(Book.class))).willReturn(book);

        var result = service.newBook(register);

        assertThat(result).isNotNull();
        assertThat(result.name()).isEqualTo(register.name());

        then(repository).should(times(1)).existsByName(register.name());
        then(repository).should(times(1)).save(any(Book.class));
    }

    @Test
    @DisplayName("Deve retornar Exception de livro ja existe")
    void shouldThrowExceptionAlreadyExists() {
        var bookResponse = Book.from(register);
        bookResponse.setId(1L);

        given(repository.existsByName(register.name())).willReturn(true);

        assertThatThrownBy(()-> service.newBook(register)).isInstanceOf(BookAlreadyExistsException.class).hasMessage("Já existe um livro com esse nome registrado");

        then(repository).should(times(1)).existsByName(register.name());
        then(repository).should(never()).save(any(Book.class));
    }
}
