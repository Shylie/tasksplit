package com.task.split.workareamember;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import com.task.split.workarea.WorkArea;
import com.task.split.workarea.WorkAreaRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import com.task.split.workareamember.dto.CreateUpdateWorkAreaMemberDTO;
import com.task.split.workareamember.dto.WorkAreaMemberDTO;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class WorkAreaMemberService {

    private final WorkAreaMemberRepository workAreaMembers;
    private final WorkAreaRepository workAreas;

    // *** CREATE WORK AREA MEMBER ***
    public WorkAreaMemberDTO createWorkAreaMember(CreateUpdateWorkAreaMemberDTO workAreaMemberDTO) {
        WorkAreaMember workAreaMember = new WorkAreaMember();
        workAreaMember.setWorkArea(getWorkArea(workAreaMemberDTO.workAreaId()));
        workAreaMember.setUserId(workAreaMemberDTO.userId());
        workAreaMember.setRole(workAreaMemberDTO.role());
        return convertToDTO(workAreaMembers.save(workAreaMember));
    }

    // *** GET WORK AREA MEMBERS***
    public List<WorkAreaMemberDTO> getWorkAreaMembers() {
        return workAreaMembers.findAllWorkAreaMemberDTOs();
    }

    // *** GET WORK AREA MEMBER ***
    public Optional<WorkAreaMemberDTO> getWorkAreaMember(Integer id) {
        return workAreaMembers.findById(id).map(this::convertToDTO);
    }

    // *** UPDATE WORK AREA MEMBER ***
    public boolean updateWorkAreaMember(Integer id, CreateUpdateWorkAreaMemberDTO updateWorkAreaMember) {
        Optional<WorkAreaMember> result = workAreaMembers.findById(id);
        if (result.isEmpty())
            return false;
        WorkAreaMember workAreaMember = result.get();
        workAreaMember.setWorkArea(getWorkArea(updateWorkAreaMember.workAreaId()));
        workAreaMember.setUserId(updateWorkAreaMember.userId());
        workAreaMember.setRole(updateWorkAreaMember.role());
        workAreaMembers.save(workAreaMember);
        return true;
    }

    // *** DELETE WORK AREA MEMBER
    public boolean deleteWorkAreaMember(Integer id) {
        if (!workAreaMembers.existsById(id))
            return false;
        workAreaMembers.deleteById(id);
        return true;
    }

    // *** Shared ***
    private WorkArea getWorkArea(Integer id) {
        return workAreas.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    public WorkAreaMemberDTO convertToDTO(WorkAreaMember workAreaMember) {
        return new WorkAreaMemberDTO(
                workAreaMember.getId(),
                workAreaMember.getWorkArea().getId(),
                workAreaMember.getUserId(),
                workAreaMember.getRole());
    }
}
