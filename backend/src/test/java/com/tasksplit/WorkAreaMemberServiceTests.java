package com.tasksplit;

import com.tasksplit.workareamember.WorkAreaMemberService;
import com.tasksplit.workareamember.dto.CreateUpdateWorkAreaMemberDTO;
import com.tasksplit.workareamember.dto.WorkAreaMemberDTO;
import com.tasksplit.workarea.WorkAreaService;
import com.tasksplit.workarea.dto.CreateUpdateWorkAreaDTO;
import com.tasksplit.workarea.dto.WorkAreaDTO;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Transactional
class WorkAreaMemberServiceTests {
    @Autowired
    private WorkAreaMemberService workAreaMembers;

    @Autowired
    private WorkAreaService workAreas;

    @Test
    void listProjectsTheSameFieldsAndIdAsSingleWorkAreaMemberLookups() {
        WorkAreaDTO area = workAreas.createWorkArea(new CreateUpdateWorkAreaDTO("First", 1));
        WorkAreaMemberDTO created = workAreaMembers.createWorkAreaMember(new CreateUpdateWorkAreaMemberDTO(area.id(), 2, "member"));
        assertThat(workAreaMembers.getWorkAreaMembers()).contains(created);
        assertThat(workAreaMembers.getWorkAreaMember(created.id())).contains(created);

        assertThat(workAreaMembers.updateWorkAreaMember(created.id(), new CreateUpdateWorkAreaMemberDTO(area.id(), 2, "admin"))).isTrue();
        assertThat(workAreaMembers.getWorkAreaMembers()).contains(new WorkAreaMemberDTO(created.id(), area.id(), 2, "admin"));

        assertThat(workAreaMembers.deleteWorkAreaMember(created.id())).isTrue();
        assertThat(workAreaMembers.getWorkAreaMember(created.id())).isEmpty();
        assertThat(workAreaMembers.getWorkAreaMembers()).extracting(WorkAreaMemberDTO::id).doesNotContain(created.id());
    }
}
