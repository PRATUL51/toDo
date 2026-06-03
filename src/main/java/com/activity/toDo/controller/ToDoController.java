package com.activity.toDo.controller;

import com.activity.toDo.entity.ToDo;
import com.activity.toDo.service.ToDoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/toDo")
public class ToDoController {

    @Autowired
    ToDoService service;

    @PostMapping("/add")
    public String addTask(@RequestBody ToDo toDo){
        service.addTask(toDo);
        return "Task added Successfully!!";
    }

    @GetMapping("/fetch")
    public List<ToDo> getData(){
        return service.fetchData();
    }
}
