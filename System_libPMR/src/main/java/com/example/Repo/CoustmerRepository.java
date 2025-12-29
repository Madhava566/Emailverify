package com.example.Repo;



import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;


import com.example.Models.Coustomer;

@Repository
public interface CoustmerRepository extends JpaRepository<Coustomer, Long> {

}