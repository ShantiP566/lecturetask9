package com.sjangam.lecturetask9.lecturetask9.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Home {

    @GetMapping("/")
    public String greetings() {
        return "hello from lecturetask9\n" + System.currentTimeMillis();
    }
}
