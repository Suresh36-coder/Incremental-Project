package com.examly.springapp.service;

import java.util.List;

import com.examly.springapp.model.Book;

public interface BookService {

    public Book addBook(Book book);

    public List<Book> getAllBooks();

    public Book getBookById(Long bookId);

    public Book updateBook(Book book, Long bookId);

    public List<Book> getBooksByCategoryName(String categoryName);

    public List<Book> getBookByTitle(String title);

    
}
