package com.example.ioc;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Artist {
    int age;

    @Autowired
    @Qualifier("marker")
    DrawingTool dt;

    public void create() {
        System.out.println("i am creating art");
    }

    public void showcase() {
        dt.draw();
    }
}
