package com.example.Librarymanagement_system.Service;

import java.util.List;
import java.util.Optional;

import com.example.Librarymanagement_system.Models.Student;

public interface StudentService {

    


    Student saveStudent(Student student);

    Optional<Student> findByEmail(String email);

    Optional<Student> findById(Long id);

    Optional<Student> findByPhoneNumber(String phoneNumber);

    Student updateStudent(Long id, Student updatedStudent);

    void deleteStudent(Long id);

    List<Student> getAllStudents();  
}


