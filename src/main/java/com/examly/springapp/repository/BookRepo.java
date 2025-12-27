package com.examly.springapp.repository;
import java.util.*;

import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.examly.springapp.model.Book;

@Repository
public interface BookRepo extends JpaRepository<Book, Long> {
    public List<Book> findByBookCategory_CategoryName(String categoryName);
    public List<Book> findByTitle(String title);
}
