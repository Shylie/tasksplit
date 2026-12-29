package com.task.split;

import com.task.split.workarea.WorkAreaService;
import com.task.split.workarea.dto.CreateUpdateWorkAreaDTO;
import com.task.split.workarea.dto.WorkAreaDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
class WorkAreaServiceTests {
    @Autowired
    private WorkAreaService workAreas;

    @Test
    void listProjectsTheSameFieldsAndIdAsSingleWorkAreaLookups() {
        WorkAreaDTO created = workAreas.createWorkArea(new CreateUpdateWorkAreaDTO("First", 1));
        assertThat(created.createdAt()).isNotNull();
        assertThat(workAreas.getWorkAreas()).contains(created);
        assertThat(workAreas.getWorkArea(created.id())).contains(created);

        assertThat(workAreas.updateWorkArea(created.id(), new CreateUpdateWorkAreaDTO("Edited", 1))).isTrue();
        assertThat(workAreas.getWorkAreas()).contains(new WorkAreaDTO(created.id(), "Edited", 1, created.createdAt()));

        assertThat(workAreas.deleteWorkArea(created.id())).isTrue();
        assertThat(workAreas.getWorkArea(created.id())).isEmpty();
        assertThat(workAreas.getWorkAreas()).extracting(WorkAreaDTO::id).doesNotContain(created.id());
    }
}
