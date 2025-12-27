package com.examly.springapp.service;

import com.examly.springapp.model.BookCategory;

import java.util.List;

import org.springframework.data.domain.Page;


public interface BookCategoryService {

   public BookCategory addBookCategory(BookCategory category);

   public List<BookCategory> getAllBookCategories();

   public BookCategory getBookCategoryById(Long id);

   public BookCategory updateBookCategory( BookCategory category,Long id);

   Page<BookCategory> getPage(int page,int size);

   


}
