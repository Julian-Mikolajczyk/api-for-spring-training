package com.example.library.lifecycle;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
public class CounterBean {
    private int counter = 0;
    public int incrementAndGet() {
        return ++counter;
    }
}
