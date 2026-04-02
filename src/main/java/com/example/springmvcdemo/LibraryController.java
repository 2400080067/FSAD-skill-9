package com.example.springmvcdemo;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
public class LibraryController {

    List<Book> bookList = new ArrayList<>();

    // 2. Welcome message
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Online Library System!";
    }

    // 3. Count
    @GetMapping("/count")
    public int getCount() {
        return 100;
    }

    // 4. Price
    @GetMapping("/price")
    public double getPrice() {
        return 499.99;
    }

    // 5. Get books list
    @GetMapping("/books")
    public List<String> getBooks() {
        return Arrays.asList("Java", "Python", "Spring Boot");
    }

    // 6. Get book by ID
    @GetMapping("/books/{id}")
    public String getBookById(@PathVariable int id) {
        return "Details of Book ID: " + id;
    }

    // 7. Search by title
    @GetMapping("/search")
    public String searchBook(@RequestParam String title) {
        return "Searching for book: " + title;
    }

    // 8. Author
    @GetMapping("/author/{name}")
    public String getAuthor(@PathVariable String name) {
        return "Books written by: " + name;
    }

    // 9. Add Book
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {
        bookList.add(book);
        return "Book added successfully!";
    }

    // 10. View Books
    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {
        return bookList;
    }
}