package com.Library.Management.Repo;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Library.Management.Entity.Books;

import java.awt.print.Book;
import java.util.Optional;

@Repository
public interface BookRepo extends JpaRepository<Books, Long> {
    Optional<Books> findById(Long id);
}

