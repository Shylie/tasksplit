package com.task.split.task;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import com.task.split.task.dto.CreateUpdateTaskDTO;
import com.task.split.task.dto.TaskDTO;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository tasks;

    // *** CREATE TASK ***
    public TaskDTO createTask(CreateUpdateTaskDTO taskDTO) {
        Task task = new Task();
        task.setTitle(taskDTO.title());
        task.setDescription(taskDTO.description());
        return convertToDTO(tasks.save(task));
    }

    // *** GET TASKS***
    public List<TaskDTO> getTasks() {
        return tasks.findAllTaskDTOs();
    }

    // *** GET TASK ***
    public Optional<TaskDTO> getTask(Integer id) {
        return tasks.findById(id).map(this::convertToDTO);
    }

    // *** UPDATE TASK ***
    public boolean updateTask(Integer id, CreateUpdateTaskDTO updateTask) {
        Optional<Task> result = tasks.findById(id);
        if (result.isEmpty())
            return false;
        Task task = result.get();
        task.setTitle(updateTask.title());
        task.setDescription(updateTask.description());
        tasks.save(task);
        return true;
    }

    // *** DELETE TASK
    public boolean deleteTask(Integer id) {
        if (!tasks.existsById(id))
            return false;
        tasks.deleteById(id);
        return true;
    }

    // *** Shared ***
    public TaskDTO convertToDTO(Task task) {
        return new TaskDTO(
                task.getId(),
                task.getTitle(),
                task.getDescription());
    }
}
