package com.task.split.task;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.task.split.task.dto.TaskDTO;

public interface TaskRepository extends JpaRepository<Task, Integer> {

    @Query("select new com.task.split.task.dto.TaskDTO(t.id, t.title, t.description) from Task t")
    List<TaskDTO> findAllTaskDTOs();
}
