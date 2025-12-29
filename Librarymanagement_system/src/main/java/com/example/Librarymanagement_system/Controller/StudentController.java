package com.example.Librarymanagement_system.Controller;








import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.Librarymanagement_system.Models.Student;
import com.example.Librarymanagement_system.Service.StudentService;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

 
    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody Student student) {
        if (!student.getPassword().equals(student.getConfirmPassword())) {
            return ResponseEntity.badRequest().body("Passwords do not match.");
        }
        return ResponseEntity.ok(studentService.saveStudent(student));
    }

 // Login
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Student loginRequest) {
        String email = loginRequest.getEmail();
        String password = loginRequest.getPassword();

        if (email == null || password == null) {
            return ResponseEntity.badRequest().body("Email and password must be provided.");
        }

        Optional<Student> studentOpt = studentService.findByEmail(email);

        if (studentOpt.isEmpty()) {
            return ResponseEntity.status(404).body("Student not found with email: " + email);
        }

        Student student = studentOpt.get();

        // Debug logs
        System.out.println("Login attempt:");
        System.out.println("Provided email: " + email);
        System.out.println("Stored password: " + student.getPassword());
        System.out.println("Provided password: " + password);

        if (!student.getPassword().equals(password)) {
            return ResponseEntity.status(401).body("Incorrect password.");
        }

        return ResponseEntity.ok("Login successful.");
    }

    // Get student by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getStudentById(@PathVariable Long id) {
        return studentService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Get student by email
    @GetMapping("/email/{email}")
    public ResponseEntity<?> getStudentByEmail(@PathVariable String email) {
        return studentService.findByEmail(email)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Get student by phone number
    @GetMapping("/phone/{phone}")
    public ResponseEntity<?> getStudentByPhone(@PathVariable String phone) {
        return studentService.findByPhoneNumber(phone)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Update student
    @PutMapping("/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable Long id, @RequestBody Student updatedStudent) {
        return ResponseEntity.ok(studentService.updateStudent(id, updatedStudent));
    }

    // Delete student
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.ok("Student deleted successfully.");
    }
}
