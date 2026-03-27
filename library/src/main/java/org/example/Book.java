package org.example;

import java.time.LocalDate;
import java.util.Objects;

public class Book {
    public static final int AUTHOR_=4;
    public static final int DUE_DATE_=5;
    public static final int ISBN_=0;
    public static final int PAGE_COUNT_ = 3;
    public static final int SUBJECT_ = 2;
    public static final int TITLE_ = 1;
    private String author;
    private LocalDate dueDate;
    private String isbn;
    private int pageCount;
    private String subject;
    private String title;


    public Book(String author, String isbn , String subject, int pageCount, String title, LocalDate dueDate){this.author= author;
    this.isbn = isbn;
    this.subject = subject;
    this. pageCount = pageCount;
    this.title = title;
    this.dueDate= dueDate;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public int getPageCount() {
        return pageCount;
    }

    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Book book)) return false;
        return pageCount == book.pageCount && Objects.equals(author, book.author) && Objects.equals(isbn, book.isbn) && Objects.equals(subject, book.subject) && Objects.equals(title, book.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(author, isbn, pageCount, subject, title);
    }

    public String toString(){
        StringBuilder s = new StringBuilder();
        s.append("[").append(getTitle()).append("]").append(" by [").append(getAuthor()).append("]").append(" ISBN: ").append(getIsbn()).append("]");
        return s.toString();
    }

}

