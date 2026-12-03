package com.inspirecamp7.myspringboot4labproject.service;

import com.inspirecamp7.myspringboot4labproject.controller.dto.BookDTO;
import com.inspirecamp7.myspringboot4labproject.entity.Book;
import com.inspirecamp7.myspringboot4labproject.exception.BusinessException;
import com.inspirecamp7.myspringboot4labproject.exception.ErrorCode;
import com.inspirecamp7.myspringboot4labproject.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Stream;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;

    public List<BookDTO.BookResponse> getAllBooks() {
        return bookRepository.findAll()
                .stream()
                .map(BookDTO.BookResponse::from)
                .toList();
    }

    public BookDTO.BookResponse getBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND,
                        "Book", "id", id));

        return BookDTO.BookResponse.from(book);
    }

    public BookDTO.BookResponse getBookByIsbn(String isbn){
        Book book = bookRepository.findByIsbn(isbn)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND,
                        "Book", "Isbn", isbn));

        return BookDTO.BookResponse.from(book);

    }

    public List<BookDTO.BookResponse> getBooksByAuthor(String author){
        List<Book> bookList = bookRepository.findByAuthor(author);
        Stream<Book> bookStream = bookList.stream();
        Stream<BookDTO.BookResponse> bookResponseStream =
                bookStream.map(entity -> BookDTO.BookResponse.from(entity));
        List<BookDTO.BookResponse> dtoResponseList = bookResponseStream.toList();

        return dtoResponseList;

    }

    @Transactional
    public BookDTO.BookResponse createBook(BookDTO.BookCreateRequest request){
        Book book = Book.builder()
                .title(request.getTitle())
                .author(request.getAuthor())
                .isbn(request.getIsbn())
                .price(request.getPrice())
                .publishDate(request.getPublishDate())
                .build();
        Book saveBook = bookRepository.save(book);

        return BookDTO.BookResponse.from(saveBook);
    }

    @Transactional
    public BookDTO.BookResponse updateBook(BookDTO.BookUpdateRequest request, Long id){
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.RESOURCE_NOT_FOUND,
                        "Book", "id", id));

        if(request.getTitle() != null) {
            book.setTitle(request.getTitle());
        }
        if(request.getAuthor() != null){
            book.setAuthor(request.getAuthor());
        }
        if(request.getPrice() != null){
            book.setPrice(request.getPrice());
        }
        if(request.getPublishDate() != null){
            book.setPublishDate(request.getPublishDate());
        }

        return  BookDTO.BookResponse.from(book);
    }

    @Transactional
    public void deleteBook(Long id){
        if (!bookRepository.existsById(id)) {
            throw new BusinessException(ErrorCode.RESOURCE_NOT_FOUND,
                    "Student", "id", id);
        }
        bookRepository.deleteById(id);
    }
}
