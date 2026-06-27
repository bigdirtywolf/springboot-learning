package com.test.test.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class HelloController {
    @RequestMapping("/hello")
    public String hello(){
        return "hello world";
    }

    @RequestMapping("/bye")
    public String bye(){
        return "bye world";
    }
}
