package com.example.library.service;

import com.example.library.exception.BookNotFoundException;
import com.example.library.lifecycle.LoggerBean;
import com.example.library.model.Book;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class BookService {

    private final Map<Long, Book> storage = new ConcurrentHashMap<>();
    private final AtomicLong idGen = new AtomicLong(0);
    private final LoggerBean loggerBean;

    public BookService(LoggerBean loggerBean) {
        this.loggerBean = loggerBean;
        loggerBean.log("BookService constructed");
    }

    public List<Book> findAll() {
        return new ArrayList<>(storage.values());
    }

    public Book findById(Long id) {
        Book book = storage.get(id);
        if (book == null) {
            throw new BookNotFoundException("Book with id " + id + " not found");
        }
        return book;
    }

    public List<Book> findByAuthor(String author) {
        return storage.values().stream()
                .filter(b -> b.getAuthor().equalsIgnoreCase(author))
                .collect(Collectors.toList());
    }

    public Book create(Book book) {
        long id = idGen.incrementAndGet();
        book.setId(id);
        storage.put(id, book);
        return book;
    }

    public Book update(Long id, Book updated) {
        Book existing = findById(id);
        existing.setTitle(updated.getTitle());
        existing.setAuthor(updated.getAuthor());
        existing.setYear(updated.getYear());
        storage.put(id, existing);
        return existing;
    }

    public void delete(Long id) {
        if (storage.remove(id) == null) {
            throw new BookNotFoundException("Book with id " + id + " not found");
        }
    }

    public int count() {
        return storage.size();
    }
}
