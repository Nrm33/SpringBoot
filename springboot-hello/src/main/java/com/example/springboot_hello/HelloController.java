package com.example.springboot_hello;

import org.springframework.web.bind.annotation.*;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hii! Hello This is Nikhil, I Created a Simple Java Spring Boot project to Demonstrate my Understanding";
    }

    @GetMapping("/user")
    public User getUser() {
        User user = new User();
        user.setFirstName("Nikhil");
        user.setLastName("Mali");
        user.setAge(22);
        return user;
    }

    @PostMapping("/user")
    public User createUser(@RequestBody User user) {
        return user;
    }

    @GetMapping("/exception")
    public String generateException() {
        throw new CustomException("This is a custom exception triggered by /exception endpoint");
    }
}
