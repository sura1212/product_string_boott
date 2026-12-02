package com.example.demo.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class food {
    @GetMapping("/foods")
    public String infoFood(){
        return "food";
    }
    @GetMapping("/iteam/{id}")
    public String food(@PathVariable String id){
        return"item="+id; 
    }
    @GetMapping("/category/{category}")
    public  String category(@PathVariable String category	){
        return "category="+category	;
    }
    @PostMapping("/add")
    public String Add(){
        return "updata iteam";
    }
    @PutMapping("/updata")
    public String updata(){
        return "updtaa iteam";
    }
    @DeleteMapping("/dele")
    public String delete(){
        return "delect";
    }

}
