package org.example;

import org.junit.jupiter.api.Test;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class BookTest {

    Book book = new Book("Grady Booch","1337", "education", 1337,"Head First Java", LocalDate.of(2025, 1, 1));

    @Test
    void testGetAuthor() {
        assertEquals("Grady Booch", book.getAuthor());
    }

    @Test
    void testSetAuthor() {
        book.setAuthor("New Author");
        assertEquals("New Author", book.getAuthor());
    }

    @Test
    void testGetDueDate() {
        assertEquals(LocalDate.of(2025, 1, 1), book.getDueDate());
    }

    @Test
    void testSetDueDate() {
        LocalDate newDate = LocalDate.of(2030, 5, 5);
        book.setDueDate(newDate);
        assertEquals(newDate, book.getDueDate());
    }

    @Test
    void testGetIsbn() {
        assertEquals("1337", book.getIsbn());
    }

    @Test
    void testSetIsbn() {
        book.setIsbn("9999");
        assertEquals("9999", book.getIsbn());
    }

    @Test
    void testGetPageCount() {
        assertEquals(1337, book.getPageCount());
    }

    @Test
    void testSetPageCount() {
        book.setPageCount(100);
        assertEquals(100, book.getPageCount());
    }

    @Test
    void testGetSubject() {
        assertEquals("education", book.getSubject());
    }

    @Test
    void testSetSubject() {
        book.setSubject("science");
        assertEquals("science", book.getSubject());
    }

    @Test
    void testGetTitle() {
        assertEquals("Head First Java", book.getTitle());
    }

    @Test
    void testSetTitle() {
        book.setTitle("New Title");
        assertEquals("New Title", book.getTitle());
    }

    @Test
    void testEquals() {
        Book book2 = new Book( "George Orwell", "9780451524935", "dystopian", 328, "1984", LocalDate.of(2025, 1, 1));

        assertEquals(book, book2);
    }

    @Test
    void testToString() {
        String expected = "[Head First Java] by [Grady Booch] ISBN: [1337]";
        assertEquals(expected, book.toString());
    }
}