package com.example.ioc;

import org.springframework.stereotype.Component;

@Component
public class Crayon implements DrawingTool {
    public void draw() {
        System.out.println("Drawing using Crayon");
    }
}
