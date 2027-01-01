package com.example.demo;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class HelloController {
    @GetMapping("hello")
    public String hello(){
        return "<h1>hello world</h1>";
    }
}

// @RestController
// "This class will handle web requests and return response data directly."

// @GetMapping
// "When someone sends an HTTP GET request to /hello, execute the associated method."

