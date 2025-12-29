package com.example.Service;



import org.springframework.stereotype.Service;

import com.example.Entity.Author;
import com.example.Entity.Book;
import com.example.Repo.AuthorRepository;
import com.example.Repo.BookRepository;

import java.util.*;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public BookServiceImpl(BookRepository bookRepository, AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    @Override
    public Book createBookWithAuthors(Book book) {
        List<Author> resolvedAuthors = new ArrayList<>();

        for (Author author : book.getAuthors()) {
            Optional<Author> existing = authorRepository.findByName(author.getName());
            if (existing.isPresent()) {
                resolvedAuthors.add(existing.get());
            } else {
                resolvedAuthors.add(authorRepository.save(author));
            }
        }

        book.setAuthors(resolvedAuthors);
        return bookRepository.save(book);
    }

    @Override
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    @Override
    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }

    @Override
    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }

    @Override
    public Book updateBook(Long id, Book updatedBook) {
        Book existing = bookRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Book not found"));

        existing.setTitle(updatedBook.getTitle());
        existing.setIsbn(updatedBook.getIsbn());
        existing.setCategory(updatedBook.getCategory());
        existing.setPublisher(updatedBook.getPublisher());
        existing.setTotalCopies(updatedBook.getTotalCopies());
        existing.setAvailableCopies(updatedBook.getAvailableCopies());
        existing.setAddedDate(updatedBook.getAddedDate());

        return createBookWithAuthors(existing); // reuse author logic
    }
}
