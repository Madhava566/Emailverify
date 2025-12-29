package com.example.Repo;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Entity.Book;
@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    // Add custom queries here if needed, e.g., findByIsbn, findByTitle, etc.
}
