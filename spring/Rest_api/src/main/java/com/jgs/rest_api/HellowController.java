package com.jgs.rest_api;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HellowController {
    @GetMapping("/hello")
    public String hello() {
        return "Hello World";
    }
}
