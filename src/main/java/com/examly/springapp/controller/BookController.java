package com.examly.springapp.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Book;
import com.examly.springapp.service.BookService;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @PostMapping
    public ResponseEntity<Book> addBook(@RequestBody Book book) {
        return new ResponseEntity<>(bookService.addBook(book), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        return ResponseEntity.ok(bookService.getAllBooks());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        return ResponseEntity.ok(bookService.getBookById(id));
    }

    @PutMapping("/{bookId}")
    public ResponseEntity<Book> updateBook(
            @PathVariable Long bookId,
            @RequestBody Book book) {

        Book updatedBook = bookService.updateBook(book, bookId);
        return new ResponseEntity<>(updatedBook, HttpStatus.OK);
    }

    @GetMapping("/category/{categoryName}")
    public ResponseEntity<List<Book>> getBooksByCategoryName(@PathVariable String categoryName){
        return ResponseEntity.ok(bookService.getBooksByCategoryName(categoryName));
    }

    @GetMapping("/title/{titleName}")
    public ResponseEntity<?> getBookByTitle(@PathVariable String titleName){
        List<Book> bookByTitle=bookService.getBookByTitle(titleName);
        if(bookByTitle.isEmpty())
            return ResponseEntity.status(404).body("No book found with title: "+titleName);
        return ResponseEntity.ok(bookByTitle);
    }



}
