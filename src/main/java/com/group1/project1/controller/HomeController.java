package com.group1.project1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class HomeController {
    
    @RequestMapping("/")
    public String HomeGreet(){
        return "Hello World from home section ";
    }

    @GetMapping("/about")
    public String AboutGreet(){
        return "Hello World from about section ";
    }
}   
