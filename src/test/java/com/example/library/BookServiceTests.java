package com.example.library;

import com.example.library.model.Book;
import com.example.library.service.BookService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class BookServiceTests {

    @Autowired
    BookService service;

    @Test
    void createAndFind() {
        Book b = new Book(null, "Clean Code", "Robert C. Martin", 2008);
        Book created = service.create(b);
        assertNotNull(created.getId());
        Book found = service.findById(created.getId());
        assertEquals("Clean Code", found.getTitle());
    }
}
