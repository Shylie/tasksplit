package com.tasksplit.workarea;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import com.tasksplit.workarea.dto.WorkAreaDTO;

public interface WorkAreaRepository extends JpaRepository<WorkArea, Integer> {

    @Query("select new com.tasksplit.workarea.dto.WorkAreaDTO(t.id, t.name, t.createdBy, t.createdAt) from WorkArea t")
    List<WorkAreaDTO> findAllWorkAreaDTOs();
}
