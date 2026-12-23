package com.tasksplit.task;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.tasksplit.task.dto.TaskDTO;

public interface TaskRepository extends JpaRepository<Task, Long> {

    List<TaskDTO> findAllTaskDTOs();
}
