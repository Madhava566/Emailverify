package com.Library.Management.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.Library.Management.DTO.LoginDTO;
import com.Library.Management.DTO.UserDTO;
import com.Library.Management.Entity.Author;
import com.Library.Management.Entity.Books;
import com.Library.Management.Exception.ResourceNotFoundException;
import com.Library.Management.Service.AuthorService;
import com.Library.Management.Service.BookService;
import com.Library.Management.Service.UserService;
import com.Library.Management.response.LoginResponse;

@RestController
@RequestMapping("/api")
public class LibraryController {

    @Autowired
    private BookService bookService;

    @Autowired
    private AuthorService authorService;
    @Autowired
    private UserService userService;


    @GetMapping("/books")
    public List<Books> getAllBooks() {
        return bookService.findAll();
    }

    @GetMapping("/books/{id}")
    public ResponseEntity<Books> getBookById(@PathVariable Long id) {
        Books book = bookService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id " + id));
        return ResponseEntity.ok(book);
    }

    @PostMapping("/books")
    public Books createBook(@Validated @RequestBody Books book) {
        return bookService.save(book);
    }
    @PutMapping("/books/{id}")
    public ResponseEntity<Books> updateBook(@PathVariable Long id, @Validated @RequestBody Books bookDetails) {
        Books book = bookService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id " + id));
        book.setName(bookDetails.getName());
        book.setAuthor(bookDetails.getAuthor());
        book.setYearOfPublication(bookDetails.getYearOfPublication());
        book.setGenre(bookDetails.getGenre());
        book.setDescription(bookDetails.getDescription());
        return ResponseEntity.ok(bookService.save(book));
    }

    @DeleteMapping("/books/{id}")
    public ResponseEntity<Object> deleteBook(@PathVariable Long id) {
        Books book = bookService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with id " + id));
        bookService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/authors")
    public List<Author> getAllAuthors() {
        return authorService.findAll();
    }

    @GetMapping("/authors/{id}")
    public ResponseEntity<Author> getAuthorById(@PathVariable Long id) {
        Author author = authorService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with id " + id));
        return ResponseEntity.ok(author);
    }

    @PostMapping("/authors")
    public Author createAuthor(@Validated @RequestBody Author author) {
        return authorService.save(author);
    }

    @PutMapping("/authors/{id}")
    public ResponseEntity<Author> updateAuthor(@PathVariable Long id, @Validated @RequestBody Author authorDetails) {
        Author author = authorService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with id " + id));
        author.setName(authorDetails.getName());
        author.setBiography(authorDetails.getBiography());
        return ResponseEntity.ok(authorService.save(author));
    }

    @DeleteMapping("/authors/{id}")
    public ResponseEntity<Object> deleteAuthor(@PathVariable Long id) {
        Author author = authorService.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with id " + id));
        authorService.deleteById(id);
        return ResponseEntity.noContent().build();
    }   @PostMapping("/save")
    public ResponseEntity<?> saveUser(@RequestBody UserDTO userDTO) {
        if (userService.isEmailAlreadyRegistered(userDTO.getEmail())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Email is already registered");
        }
        if (userService.isMobilenumberAlreadyRegistered(userDTO.getMobilenumber())) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Mobile number is already registered");
        }
        String id = userService.addUser(userDTO);
        return ResponseEntity.ok(id);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> loginUser(@RequestBody LoginDTO loginDTO) {
        LoginResponse loginResponse = userService.loginUser(loginDTO);
        if (loginResponse.getUserDTO() != null) {
            return ResponseEntity.ok(loginResponse);
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(loginResponse);
        }
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<UserDTO>> findAllUsers() {
        List<UserDTO> users = userService.findAllUsers();
        return ResponseEntity.ok(users);
    }


    @GetMapping("/{userid}")
    public ResponseEntity<?> findUserById(@PathVariable int userid) {
        UserDTO userDTO = userService.findUserById(userid);
        if (userDTO != null) {
            return ResponseEntity.ok(userDTO);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User not found for id: " + userid);
        }
    }

    @DeleteMapping("/deleteAll")
    public ResponseEntity<String> deleteAllUsers() {
        userService.deleteAllUsers();
        return ResponseEntity.ok("All users deleted successfully");
    }

    

    @PutMapping("/{userid}")
    public ResponseEntity<?> updateUserDetails(@PathVariable int userid, @RequestBody UserDTO updatedDetails) {
        try {
            userService.updateUserDetails(userid, updatedDetails);
            return ResponseEntity.ok("User details updated successfully");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to update user details");
        }
    }
}