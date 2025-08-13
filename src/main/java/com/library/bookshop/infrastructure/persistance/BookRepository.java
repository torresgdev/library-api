package com.library.bookshop.infrastructure.persistance;

import com.library.bookshop.domain.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {

    Optional<Book> findByName(String name);

    boolean existsByName(String name);

}
