package com.activity.toDo.service;

import com.activity.toDo.entity.ToDo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ToDoService {

    List<ToDo> toDoList = new ArrayList<>();

    public void addTask(ToDo toDo){
        toDoList.add(toDo);
    }

    public List<ToDo> fetchData(){
        return toDoList;
    }
}
