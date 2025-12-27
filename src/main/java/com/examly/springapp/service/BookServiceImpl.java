package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.Book;
import com.examly.springapp.model.BookCategory;
import com.examly.springapp.repository.BookCategoryRepo;
import com.examly.springapp.repository.BookRepo;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepo bookRepo;
    private final BookCategoryRepo bookCategoryRepo;

    public BookServiceImpl(BookRepo bookRepo, BookCategoryRepo bookCategoryRepo) {
        this.bookRepo = bookRepo;
        this.bookCategoryRepo = bookCategoryRepo;
    }

     @Override
public Book addBook(Book book) {
    BookCategory category = null;
    if (book.getBookCategory() != null && book.getBookCategory().getCategoryId() != null) {
        category = bookCategoryRepo.findById(book.getBookCategory().getCategoryId()).orElse(null);
    }

    book.setBookCategory(category);
    return bookRepo.save(book);
}


    @Override
    public List<Book> getAllBooks() {
        return bookRepo.findAll();
    }

    @Override
    public Book getBookById(Long bookId) {
        return bookRepo.findById(bookId).orElse(null);
    }

    @Override
    public Book updateBook(Book book, Long bookId) {
        Book toBeUpdated = getBookById(bookId);
        if (toBeUpdated == null)
            return null;

        toBeUpdated.setTitle(book.getTitle());
        toBeUpdated.setAuthor(book.getAuthor());
        toBeUpdated.setAvailable(book.getAvailable());
        toBeUpdated.setBookCategory(book.getBookCategory());

        return bookRepo.save(toBeUpdated);
    }

    @Override
    public List<Book> getBooksByCategoryName(String categoryName){
        return bookRepo.findByBookCategory_CategoryName(categoryName);
    }

    @Override
    public List<Book> getBookByTitle(String title){
        return bookRepo.findByTitle(title);
    }

      
}
