package com.tasksplit.task;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tasksplit.task.dto.CreateTaskDTO;
import com.tasksplit.task.dto.TaskDTO;

import org.springframework.web.bind.annotation.PostMapping;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;


@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController{

    private final TaskService service;

    // TODO getTasks
    // TODO updateTask
    // TODO deleteTask

    @PostMapping
    public ResponseEntity<TaskDTO> createTask(@Valid @RequestBody CreateTaskDTO taskDTO){
        return ResponseEntity.status(201).body(service.createTask(taskDTO));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskDTO> getTask(@PathVariable Long id){
        return ResponseEntity.of(service.getTask(id));
    }



}
