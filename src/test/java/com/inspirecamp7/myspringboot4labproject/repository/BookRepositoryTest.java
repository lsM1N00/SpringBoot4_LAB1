package com.inspirecamp7.myspringboot4labproject.repository;

import com.inspirecamp7.myspringboot4labproject.entity.Book;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;
import org.springframework.transaction.annotation.Transactional;


import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class BookRepositoryTest {
    @Autowired
    BookRepository bookRepository;

    @Test
    @Transactional
    @Rollback(value = false)
    void testCreateBook(){
        Book book = new Book();
        book.setTitle("스프링 부트 입문");
        book.setAuthor("홍길동");
        book.setIsbn("9788956746425");
        book.setPrice(30000);
        book.setPublishDate(LocalDate.parse("2025-05-07"));

        Book addedBook = bookRepository.save(book);

        assertThat(addedBook).isNotNull();
        assertThat(addedBook.getTitle()).isEqualTo("스프링 부트 입문");
        assertThat(addedBook.getAuthor()).isEqualTo("홍길동");
        assertThat(addedBook.getIsbn()).isEqualTo("9788956746425");
        assertThat(addedBook.getPrice()).isEqualTo(30000);
        assertThat(addedBook.getPublishDate()).isEqualTo("2025-05-07");

        Book book2 = new Book();
        book2.setTitle("JPA 프로그래밍");
        book2.setAuthor("박둘리");
        book2.setIsbn("9788956746432");
        book2.setPrice(35000);
        book2.setPublishDate(LocalDate.of(2025, 4, 30));

        Book addedBook2 = bookRepository.save(book2);

        assertThat(addedBook2.getTitle()).isEqualTo("JPA 프로그래밍");
        assertThat(addedBook2.getAuthor()).isEqualTo("박둘리");
        assertThat(addedBook2.getIsbn()).isEqualTo("9788956746432");
        assertThat(addedBook2.getPrice()).isEqualTo(35000);
        assertThat(addedBook2.getPublishDate()).isEqualTo("2025-04-30");
    }


    @Test
    void testFindByIsbn(){
        Book existBook = bookRepository.findByIsbn("9788956746432")
                .orElseThrow(() -> new RuntimeException("Book Not Found"));
        assertThat(existBook.getId()).isNotNull();

//        Book notExistBook = bookRepository.findByIsbn("12314343")
//                .orElseThrow(() -> new RuntimeException("Book Not Found"));
//        assertThat(notExistBook.getId()).isNull();
    }


    @Test
    void testFindByAuthor(){
        Book existBook = bookRepository.findByAuthor("홍길동")
                .orElseThrow(() -> new RuntimeException("Book Not Found"));
        assertThat(existBook.getId()).isNotNull();

//        Book notExistBook = bookRepository.findByAuthor("홍희동")
//                .orElseThrow(() -> new RuntimeException("Book Not Found"));
//        assertThat(notExistBook.getId()).isNull();

    }


    @Test
    @Transactional
    @Rollback(value = false)
    void testUpdateBook(){
        Book book = bookRepository.findByAuthor("홍길동")
                .orElseThrow(() -> new RuntimeException("Book Not Found"));
        book.setPrice(600000);
        assertThat(book.getPrice()).isEqualTo(600000);
    }


    @Test
    @Transactional
    @Rollback(value = false)
    void testDeleteBook(){
        Book deleteBook = bookRepository.findByAuthor("박둘리")
                .orElseThrow(() -> new RuntimeException("Book Not Found"));
        bookRepository.delete(deleteBook);
    }
}