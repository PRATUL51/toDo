package com.activity.toDo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/toDo")
public class ToDoController {

    @GetMapping("/fetch")
    public String getData(){
        return "Hello World!!";
    }
}
