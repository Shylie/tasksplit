package com.tasksplit.workareamember;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.tasksplit.workareamember.dto.WorkAreaMemberDTO;

public interface WorkAreaMemberRepository extends JpaRepository<WorkAreaMember, Integer> {

    @Query("select new com.tasksplit.workareamember.dto.WorkAreaMemberDTO(t.id, t.workArea.id, t.userId, t.role) from WorkAreaMember t")
    List<WorkAreaMemberDTO> findAllWorkAreaMemberDTOs();
}
