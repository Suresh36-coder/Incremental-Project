package com.examly.springapp.service;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.BookCategory;
import com.examly.springapp.repository.BookCategoryRepo;

@Service
public class BookCategoryServiceImpl implements BookCategoryService {
    @Autowired
    BookCategoryRepo bookcrepo;
    public BookCategoryServiceImpl(BookCategoryRepo bookcrepo){
        this.bookcrepo=bookcrepo;
    }

    
    public BookCategory addBookCategory(BookCategory bookc){
        return bookcrepo.save(bookc);
    }
    
    public List<BookCategory> getAllBookCategories(){
        List<BookCategory> bookcategories=bookcrepo.findAll();
        if(bookcategories.isEmpty())
            return new ArrayList<>();
        return bookcategories;
    }
    
    public BookCategory getBookCategoryById(Long id ){
        return bookcrepo.findById(id).orElse(null);
    }

    
    public BookCategory updateBookCategory(BookCategory bookc,Long id){
        BookCategory toBeUpdated=getBookCategoryById(id);
        if(toBeUpdated==null)
            return null;
        toBeUpdated.setCategoryName(bookc.getCategoryName());
        return bookcrepo.save(toBeUpdated);
    }
    
    public Page<BookCategory> getPage(int page,int size)
    {
        return bookcrepo.findAll(PageRequest.of(page,size));
    }
}