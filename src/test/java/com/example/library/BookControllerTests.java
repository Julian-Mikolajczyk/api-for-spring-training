package com.example.library;

import com.example.library.model.Book;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.*;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class BookControllerTests {

    @LocalServerPort
    int port;

    @Autowired
    private TestRestTemplate rest;

    private String url(String path) {
        return "http://localhost:" + port + path;
    }

    @BeforeEach
    void setupAuth() {
        rest = rest.withBasicAuth("user", "password");
    }

    @Test
    void getBooksShouldReturn200() {
        ResponseEntity<String> response = rest.getForEntity(url("/books"), String.class);
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    void createThenFetch() {
        Book payload = new Book(null, "DDD", "Eric Evans", 2003);
        ResponseEntity<Book> created = rest.postForEntity(url("/books"), payload, Book.class);
        assertEquals(HttpStatus.CREATED, created.getStatusCode());
        Long id = created.getBody().getId();
        ResponseEntity<Book> fetched = rest.getForEntity(url("/books/" + id), Book.class);
        assertEquals(HttpStatus.OK, fetched.getStatusCode());
        assertEquals("DDD", fetched.getBody().getTitle());
    }
}
