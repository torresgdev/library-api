package com.library.bookshop;


import com.library.bookshop.application.dto.BookRegisterDTO;
import com.library.bookshop.application.dto.BookUpdateDTO;
import com.library.bookshop.application.service.BookService;
import com.library.bookshop.domain.exception.BookAlreadyExistsException;
import com.library.bookshop.domain.exception.BookNotFoundException;
import com.library.bookshop.domain.model.Book;
import com.library.bookshop.infrastructure.persistance.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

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

    @Test
    @DisplayName("Deve retornar uma lista com todos os Lirvors registrados")
    void shouldReturnListWithBooks() {
        var bookList = List.of(book, new Book());
        given(repository.findAll()).willReturn(bookList);

        var result = service.findAll();

        assertThat(result).isNotNull().hasSize(2);
        assertThat(result.get(0).name()).isEqualTo(bookList.get(0).getName());

        then(repository).should(times(1)).findAll();
    }

    @Test
    @DisplayName("Deve buscar um livro por ID com sucesso")
    void shouldReturnBookById_Success() {
        given(repository.findById(book.getId())).willReturn(Optional.of(book));

        var result = service.findById(book.getId());

        assertThat(result).isNotNull();
        assertThat(result.id()).isEqualTo(book.getId());

        then(repository).should(times(1)).findById(book.getId());
    }

    @Test
    @DisplayName("Deve lançar uma Exception quando o livro não for encontrado por ID")
    void shouldReturnBookById_Fail() {
        given(repository.findById(book.getId())).willReturn(Optional.empty());

        assertThatThrownBy(() -> service.findById(book.getId())).isInstanceOf(BookNotFoundException.class)
                .hasMessage("Livro com ID: " +book.getId()+ "não existe");

        then(repository).should(times(1)).findById(book.getId());
    }

    @Test
    @DisplayName("Deve atualizar um livro com sucesso")
    void shouldUpdateBook_Success() {
        var updateDTO = new BookUpdateDTO(Optional.of("Novo Título"), Optional.empty(), Optional.empty());

        given(repository.findById(book.getId())).willReturn(Optional.of(book));
        given(repository.save(any(Book.class))).willReturn(book);

        var result = service.updateBook(book.getId(), updateDTO);

        assertThat(result).isNotNull();
        assertThat(result.name()).isEqualTo("Novo Título");

        then(repository).should(times(1)).findById(book.getId());
        then(repository).should(times(1)).save(any(Book.class));

    }

    @Test
    @DisplayName("Deve lançar uma exception ao tentar atualizar um livro nao encontrado")
    void shouldNotUpdateBook() {
        var update = new BookUpdateDTO(Optional.of("Novo Título"), Optional.empty(), Optional.empty());
        given(repository.findById(book.getId())).willReturn(Optional.empty());

        assertThatThrownBy(()-> service.updateBook(book.getId(), update)).isInstanceOf(BookNotFoundException.class).hasMessage("Livro com ID: " +book.getId()+ "não existe");

        then(repository).should(times(1)).findById(book.getId());
        then(repository).should(never()).save(any(Book.class));
    }

    @Test
    @DisplayName("Deve excluir um livro com sucesso")
    void shouldDeleteBook_Success() {
        given(repository.existsById(book.getId())).willReturn(true);
        service.deleteBook(book.getId());

        then(repository).should(times(1)).existsById(book.getId());
        then(repository).should(times(1)).deleteById(book.getId());
    }

    @Test
    @DisplayName("Deve lançar uma Exception de livro nao encontrado para deletar")
    void shouldThrowExceptionNotFoundForDelete() {
        given(repository.existsById(book.getId())).willReturn(false);

        assertThatThrownBy(()-> service.deleteBook(book.getId())).isInstanceOf(BookNotFoundException.class).hasMessage("Livro com ID: " +book.getId()+ "não existe");
    }


}
