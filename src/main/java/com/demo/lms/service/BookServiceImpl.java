package com.demo.lms.service;

import com.demo.lms.persistence.entity.Book;
import com.demo.lms.persistence.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    @Autowired
    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public boolean addBook(Book book) {
        if (book == null || book.getIsbn() == null) {
            throw new IllegalArgumentException("Book or ISBN cannot be null");
        }

        if (bookRepository.findByIsbn(book.getIsbn()).isPresent()) {
            return false;
        }

        bookRepository.save(book);
        return true;
    }

    @Override
    public boolean updateBook(Book book) {

        if (book == null || book.getIsbn() == null) {
            return false;
        }

        Optional<Book> optionalBook =
                bookRepository.findByIsbn(book.getIsbn());

        if (optionalBook.isEmpty()) {
            return false;
        }

        Book existingBook = optionalBook.get();
        existingBook.setBookname(book.getBookname());
        existingBook.setAuthor(book.getAuthor());
        existingBook.setCategory(book.getCategory());
        existingBook.setTotal_copies(book.getTotal_copies());
        existingBook.setAvailable_copies(book.getAvailable_copies());

        bookRepository.save(existingBook);
        return true;
    }

    @Override
    public boolean deleteBook(String isbn) {

        Optional<Book> bookOpt = bookRepository.findByIsbn(isbn);

        if (bookOpt.isPresent()) {
            bookRepository.delete(bookOpt.get());
            return true;
        }
        return false;
    }
}



