package com.example.Repo;

import java.util.List;
import java.util.Optional;

import com.example.Entity.Userlibrary;

public interface UserRepo {

	Userlibrary save(Userlibrary userlibrary);

	List<Userlibrary> findAll();

	Optional<Userlibrary> findById(int userId);

	void deleteById(int userId);

}
