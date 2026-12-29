package com.task.split.workarea;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.task.split.workarea.dto.WorkAreaDTO;

public interface WorkAreaRepository extends JpaRepository<WorkArea, Integer> {

    @Query("select new com.task.split.workarea.dto.WorkAreaDTO(t.id, t.name, t.createdBy, t.createdAt) from WorkArea t")
    List<WorkAreaDTO> findAllWorkAreaDTOs();
}
