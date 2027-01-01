package com.tasksplit;

import com.tasksplit.task.TaskService;
import com.tasksplit.task.dto.CreateUpdateTaskDTO;
import com.tasksplit.task.dto.TaskDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
class TaskServiceTests {
    @Autowired
    private TaskService tasks;

    @Test
    void listProjectsTheSameFieldsAndIdAsSingleTaskLookups() {
        TaskDTO created = tasks.createTask(new CreateUpdateTaskDTO("First", "Details"));
        assertThat(tasks.getTasks()).contains(created);
        assertThat(tasks.getTask(created.id())).contains(created);

        assertThat(tasks.updateTask(created.id(), new CreateUpdateTaskDTO("Edited", "Updated"))).isTrue();
        assertThat(tasks.getTasks()).contains(new TaskDTO(created.id(), "Edited", "Updated"));

        assertThat(tasks.deleteTask(created.id())).isTrue();
        assertThat(tasks.getTask(created.id())).isEmpty();
        assertThat(tasks.getTasks()).extracting(TaskDTO::id).doesNotContain(created.id());
    }
}
