package com.learn.app.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AppController {
@GetMapping()
    public String display(){
    //added this change
    return "Hello world Arjun! Reddy How are you  doing good job";
}
}
