package com.tasksplit.task;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import com.tasksplit.task.dto.CreateTaskDTO;
import com.tasksplit.task.dto.TaskDTO;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository tasks;

    // TODO update task and DTO
    // TODO DTO for delete

    // *** CREATE TASK ***
    public TaskDTO createTask(CreateTaskDTO taskDTO) {
        Task task = new Task();
        task.setTitle(taskDTO.title());
        task.setDetail(taskDTO.detail());
        return convertToDTO(tasks.save(task));
    }

    // *** GET TASKS***
    // TODO will need changed with with auth
    public List<Task> getTasks() {
        return tasks.findAll();
    }

    // *** GET TASK ***
    // TODO will need changed with with auth
    public Optional<TaskDTO> getTask(Long id) {
        return tasks.findById(id).map(this::convertToDTO);
    }

    // *** UPDATE TASK ***
    public void updateTask(Long id) {

    }

    // *** DELETE TASK
    public boolean deleteNote(Long id) {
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
                task.getDetail());
    }
}
