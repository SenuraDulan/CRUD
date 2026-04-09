package com.Senura.webApp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @RequestMapping("/")
    public String greet(){
        return "Hello, welcome to Home";
    }

    @RequestMapping("/about")
    public String about(){
        return "This is about us section";
    }

}
