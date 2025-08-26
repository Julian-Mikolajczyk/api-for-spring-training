package com.example.library.controller;

import com.example.library.lifecycle.CounterBean;
import com.example.library.service.BookService;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    private final ObjectProvider<CounterBean> counterProvider;
    private final BookService bookService;

    public HelloController(ObjectProvider<CounterBean> counterProvider, BookService bookService) {
        this.counterProvider = counterProvider;
        this.bookService = bookService;
    }

    @GetMapping("/hello")
    public String hello() {
        CounterBean c = counterProvider.getObject();
        int n = c.incrementAndGet();
        return "Hello from Library API! (prototype counter instance value=" + n + "), books=" + bookService.count();
    }
}
