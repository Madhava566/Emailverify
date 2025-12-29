package com.example.Service;



import java.util.List;
import java.util.Optional;

import com.example.Entity.Book;

public interface BookService {
    Book createBookWithAuthors(Book book);
    List<Book> getAllBooks();
    Optional<Book> getBookById(Long id);
    void deleteBook(Long id);
    Book updateBook(Long id, Book updatedBook);
}
