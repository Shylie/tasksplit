package com.task.split.task;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.task.split.task.dto.CreateUpdateTaskDTO;
import com.task.split.task.dto.TaskDTO;

import org.springframework.web.bind.annotation.PostMapping;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService service;

    // *** CREATE TASK ***
    @PostMapping
    public ResponseEntity<TaskDTO> createTask(@Valid @RequestBody CreateUpdateTaskDTO taskDTO) {
        return ResponseEntity.status(201).body(service.createTask(taskDTO));
    }

    // *** GET TASK ***
    @GetMapping("/{id}")
    public ResponseEntity<TaskDTO> getTask(@PathVariable Integer id) {
        return ResponseEntity.of(service.getTask(id));
    }

    // *** GET TASKS ***
    @GetMapping()
    public ResponseEntity<List<TaskDTO>> getTasks() {
        return ResponseEntity.ok(service.getTasks());
    }

    // *** UPDATE TASK ***
    @PutMapping("/{id}")
    public ResponseEntity<Void> updateTask(@PathVariable Integer id, @Valid @RequestBody CreateUpdateTaskDTO taskDTO) {
        return service.updateTask(id, taskDTO)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }

    // *** DELETE TASK
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Integer id) {
        return service.deleteTask(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }

}
