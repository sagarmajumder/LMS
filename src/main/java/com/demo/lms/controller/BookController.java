package com.demo.lms.controller;

import com.demo.lms.persistence.entity.Book;
import com.demo.lms.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/book")
public class BookController {

    @Autowired
    private BookService bookService;

    @PostMapping("/add")
    public ResponseEntity<String> addBook(@RequestBody Book book) {

        boolean added = bookService.addBook(book);

        if (added) {
            return ResponseEntity.ok("Book added successfully");
        } else {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Book already exists");
        }
    }

    @PutMapping("/update")
    public ResponseEntity<String> updateBook(@RequestBody Book book) {

        boolean updated = bookService.updateBook(book);
        return updated
                ? ResponseEntity.ok("Book updated successfully")
                : ResponseEntity.status(HttpStatus.NOT_FOUND).body("Book not found");
    }


    @DeleteMapping("/delete/{isbn}")
    public ResponseEntity<String> deletebook(@PathVariable String isbn){

        boolean deleted = bookService.deleteBook(isbn);

        if (deleted) {
            return ResponseEntity.ok("Book deleted successfully");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Book not found");
        }
    }
}
