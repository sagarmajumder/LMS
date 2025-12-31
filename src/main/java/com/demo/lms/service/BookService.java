package com.demo.lms.service;

import com.demo.lms.persistence.entity.Book;
import org.springframework.stereotype.Service;

@Service
public interface BookService {

    boolean addBook(Book book);

    boolean updateBook(Book book);

    boolean deleteBook(String isbn);
}
