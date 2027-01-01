package com.tasksplit.task;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.tasksplit.task.dto.TaskDTO;

public interface TaskRepository extends JpaRepository<Task, Integer> {

    @Query("select new com.tasksplit.task.dto.TaskDTO(t.id, t.title, t.description) from Task t")
    List<TaskDTO> findAllTaskDTOs();
}
