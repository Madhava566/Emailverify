package com.example.Library_Csystem.Repo;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.Library_Csystem.Models.Order;
@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

	 List<Order> findByUsername(String username);

	   
	
		



}
