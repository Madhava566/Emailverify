package com.example.Service;


import org.springframework.stereotype.Service;

import com.example.Entity.Author;
import com.example.Entity.Book;
import com.example.Repo.AuthorRepository;

import java.util.*;

@Service
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorServiceImpl(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @Override
    public Author createAuthor(Author author) {
        return authorRepository.save(author);
    }

    @Override
    public List<Book> getAllAuthors() {
        return authorRepository.findAll();
    }

    @Override
    public Optional<Author> getAuthorById(Long id) {
        return Optional.empty();
    }

    @Override
    public void deleteAuthor(Long id) {
        authorRepository.deleteById(id);
    }

    @Override
    public Author updateAuthor(Long id, Author updatedAuthor) {
        Book author = authorRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Author not found"));
        author.setName(updatedAuthor.getName());
        author.setBio(updatedAuthor.getBio());
        author.setBirthDate(updatedAuthor.getBirthDate());
        return authorRepository.save(author);
    }
}
