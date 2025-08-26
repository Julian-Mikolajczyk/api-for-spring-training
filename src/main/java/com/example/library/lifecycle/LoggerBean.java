package com.example.library.lifecycle;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class LoggerBean {

    @PostConstruct
    public void init() {
        System.out.println("[LoggerBean] @PostConstruct - initialized");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("[LoggerBean] @PreDestroy - destroyed");
    }

    public void log(String msg) {
        System.out.println("[LoggerBean] " + msg);
    }
}
