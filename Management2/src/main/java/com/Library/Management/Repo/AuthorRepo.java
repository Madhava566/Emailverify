package com.Library.Management.Repo;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Library.Management.Entity.Author;

@Repository
public interface AuthorRepo extends JpaRepository<Author, Long> {
}
