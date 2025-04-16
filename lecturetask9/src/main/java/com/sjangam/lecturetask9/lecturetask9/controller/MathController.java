package com.sjangam.lecturetask9.lecturetask9.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MathController {

    @GetMapping("/add/{n}/{m}")
    public String add(@PathVariable int n, @PathVariable int m) {
        return String.valueOf(n + m);
    }
} 