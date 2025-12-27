package com.examly.springapp.controller;


import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.BookCategory;
import com.examly.springapp.service.BookCategoryService;

@RestController
@RequestMapping("/api/book-categories")
public class BookCategoryController {

    @Autowired
    private final BookCategoryService bookcatserv;
    public BookCategoryController(BookCategoryService bookcatserv){
        this.bookcatserv=bookcatserv;
    }

    @PostMapping
    public ResponseEntity<BookCategory> addCategory(@RequestBody BookCategory category) {
        if(category==null)
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        return ResponseEntity.status(201).body(bookcatserv.addBookCategory(category));
    }

    @GetMapping
    public ResponseEntity<List<BookCategory>> getAllCategories() {
       List<BookCategory> bookcategories=bookcatserv.getAllBookCategories();
        if(bookcategories==null||bookcategories.isEmpty())
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();

        return ResponseEntity.ok(bookcategories);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getCategoryById(@PathVariable Long id) {
        BookCategory bookcat=bookcatserv.getBookCategoryById(id);
        if(bookcat==null)
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Book category not found");
        return ResponseEntity.ok(bookcat);
    }

     @PutMapping("/{id}")
     public ResponseEntity<BookCategory> updateCategory(
        @RequestBody BookCategory category,
        @PathVariable Long id) {

    BookCategory updated = bookcatserv.updateBookCategory(category, id);

    if (updated == null) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    return ResponseEntity.ok(updated);
}


    @GetMapping("/page/{page}/{size}")
        public Page<BookCategory> getPage(@PathVariable int page, @PathVariable int size) {
            return bookcatserv.getPage(page,size);
        }
    

    @DeleteMapping
    public void deleteCategory() {
     }
}