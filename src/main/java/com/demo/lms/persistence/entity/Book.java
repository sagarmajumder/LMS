package com.demo.lms.persistence.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "books")
public class Book {
    @Id
    @Column(name="isbn")
    private String isbn;

    @Column(name="title",nullable = false)
    private String bookname;

    @Column(name="author",nullable = false)
    private String author;

    @Column(name="category",nullable = false)
    private String category;

    @Column(name = "total_copies", nullable = false)
    private String total_copies;

    @Column(name="available_copies",nullable = false)
    private String available_copies;

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getBookname() {
        return bookname;
    }

    public void setBookname(String bookname) {
        this.bookname = bookname;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getTotal_copies() {
        return total_copies;
    }

    public void setTotal_copies(String total_copies) {
        this.total_copies = total_copies;
    }

    public String getAvailable_copies() {
        return available_copies;
    }

    public void setAvailable_copies(String available_copies) {
        this.available_copies = available_copies;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
}
