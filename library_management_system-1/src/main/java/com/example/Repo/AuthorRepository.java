package com.example.Repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Entity.Author;
import com.example.Entity.Book;

public interface AuthorRepository extends JpaRepository<Book, Long> { 

	Author save(Author author);

}
