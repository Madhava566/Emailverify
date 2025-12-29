package com.example.Services;


import com.example.Entity.Userlibrary;
import java.util.List;
import java.util.Optional;

public interface UserServices {

    Userlibrary createUser(Userlibrary userlibrary);

    List<Userlibrary> getAllUsers();

    Optional<Userlibrary> getUserById(int userId);

    Userlibrary updateUser(Userlibrary userlibrary);

    void deleteUser(int userId);
}
