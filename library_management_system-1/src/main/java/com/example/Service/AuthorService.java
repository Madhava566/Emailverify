package com.example.Service;



import java.util.List;
import java.util.Optional;

import com.example.Entity.Author;

public interface AuthorService {
    Author createAuthor(Author author);
    List<Author> getAllAuthors();
    Optional<Author> getAuthorById(Long id);
    void deleteAuthor(Long id);
    Author updateAuthor(Long id, Author updatedAuthor);
}
