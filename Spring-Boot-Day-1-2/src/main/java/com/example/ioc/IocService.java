package com.example.ioc;

import org.springframework.stereotype.Service;

@Service
public class IocService {
    public String welcome1() {
        return "Welcome to Library Service";
    }
}
