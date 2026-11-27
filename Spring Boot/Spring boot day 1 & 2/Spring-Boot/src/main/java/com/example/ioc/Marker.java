package com.example.ioc;

import org.springframework.stereotype.Component;

@Component
public class Marker implements DrawingTool {
    Marker() {
        System.out.println("marker object");
    }

    public void draw() {
        System.out.println("Drawing using Marker");
    }
}
