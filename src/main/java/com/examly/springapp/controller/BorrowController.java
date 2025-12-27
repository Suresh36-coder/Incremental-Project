package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/borrow")
public class BorrowController {

    @RequestMapping("/borrow/{id}")
    public String borrowBook(@PathVariable Long id) {
        return "Borrow ID: " + id;
    }
}
