package com.task.split.workarea;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.task.split.workarea.dto.CreateUpdateWorkAreaDTO;
import com.task.split.workarea.dto.WorkAreaDTO;

import org.springframework.web.bind.annotation.PostMapping;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/api/workAreas")
@RequiredArgsConstructor
public class WorkAreaController {

    private final WorkAreaService service;

    // *** CREATE WORK AREA ***
    @PostMapping
    public ResponseEntity<WorkAreaDTO> createWorkArea(@Valid @RequestBody CreateUpdateWorkAreaDTO workAreaDTO) {
        return ResponseEntity.status(201).body(service.createWorkArea(workAreaDTO));
    }

    // *** GET WORK AREA ***
    @GetMapping("/{id}")
    public ResponseEntity<WorkAreaDTO> getWorkArea(@PathVariable Integer id) {
        return ResponseEntity.of(service.getWorkArea(id));
    }

    // *** GET WORK AREAS ***
    @GetMapping()
    public ResponseEntity<List<WorkAreaDTO>> getWorkAreas() {
        return ResponseEntity.ok(service.getWorkAreas());
    }

    // *** UPDATE WORK AREA ***
    @PutMapping("/{id}")
    public ResponseEntity<Void> updateWorkArea(@PathVariable Integer id, @Valid @RequestBody CreateUpdateWorkAreaDTO workAreaDTO) {
        return service.updateWorkArea(id, workAreaDTO)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }

    // *** DELETE WORK AREA
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWorkArea(@PathVariable Integer id) {
        return service.deleteWorkArea(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }

}
