package com.example.product.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class product {
    @GetMapping("/product/{name}")
    public  String product(@PathVariable String name){
        return " product name"+name;
    }

    
}
