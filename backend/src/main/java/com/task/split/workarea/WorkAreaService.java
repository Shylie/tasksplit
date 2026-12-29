package com.task.split.workarea;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import com.task.split.workarea.dto.CreateUpdateWorkAreaDTO;
import com.task.split.workarea.dto.WorkAreaDTO;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class WorkAreaService {

    private final WorkAreaRepository workAreas;

    // *** CREATE WORK AREA ***
    public WorkAreaDTO createWorkArea(CreateUpdateWorkAreaDTO workAreaDTO) {
        WorkArea workArea = new WorkArea();
        workArea.setName(workAreaDTO.name());
        workArea.setCreatedBy(workAreaDTO.createdBy());
        workArea.setCreatedAt(LocalDateTime.now().truncatedTo(ChronoUnit.MICROS));
        return convertToDTO(workAreas.save(workArea));
    }

    // *** GET WORK AREAS***
    public List<WorkAreaDTO> getWorkAreas() {
        return workAreas.findAllWorkAreaDTOs();
    }

    // *** GET WORK AREA ***
    public Optional<WorkAreaDTO> getWorkArea(Integer id) {
        return workAreas.findById(id).map(this::convertToDTO);
    }

    // *** UPDATE WORK AREA ***
    public boolean updateWorkArea(Integer id, CreateUpdateWorkAreaDTO updateWorkArea) {
        Optional<WorkArea> result = workAreas.findById(id);
        if (result.isEmpty())
            return false;
        WorkArea workArea = result.get();
        workArea.setName(updateWorkArea.name());
        workAreas.save(workArea);
        return true;
    }

    // *** DELETE WORK AREA
    public boolean deleteWorkArea(Integer id) {
        if (!workAreas.existsById(id))
            return false;
        workAreas.deleteById(id);
        return true;
    }

    // *** Shared ***
    public WorkAreaDTO convertToDTO(WorkArea workArea) {
        return new WorkAreaDTO(
                workArea.getId(),
                workArea.getName(),
                workArea.getCreatedBy(),
                workArea.getCreatedAt());
    }
}
