package com.inspirecamp7.myspringboot4labproject.repository;

import com.inspirecamp7.myspringboot4labproject.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {
    Optional<Book> findByIsbn(String isbn);
    Optional<Book> findByAuthor(String author);
}
