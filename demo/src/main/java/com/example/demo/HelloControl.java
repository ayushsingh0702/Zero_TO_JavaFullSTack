package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class HelloControl {


    @GetMapping("hello")
    public String Hello(){
        return "<h1>Hello</h1>";
    }

}
