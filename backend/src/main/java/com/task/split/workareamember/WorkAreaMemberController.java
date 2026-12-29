package com.task.split.workareamember;

import java.util.List;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.task.split.workareamember.dto.CreateUpdateWorkAreaMemberDTO;
import com.task.split.workareamember.dto.WorkAreaMemberDTO;

import org.springframework.web.bind.annotation.PostMapping;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/api/workArea_members")
@RequiredArgsConstructor
public class WorkAreaMemberController {

    private final WorkAreaMemberService service;

    // *** CREATE WORK AREA MEMBER ***
    @PostMapping
    public ResponseEntity<WorkAreaMemberDTO> createWorkAreaMember(@Valid @RequestBody CreateUpdateWorkAreaMemberDTO workAreaMemberDTO) {
        return ResponseEntity.status(201).body(service.createWorkAreaMember(workAreaMemberDTO));
    }

    // *** GET WORK AREA MEMBER ***
    @GetMapping("/{id}")
    public ResponseEntity<WorkAreaMemberDTO> getWorkAreaMember(@PathVariable Integer id) {
        return ResponseEntity.of(service.getWorkAreaMember(id));
    }

    // *** GET WORK AREA MEMBERS ***
    @GetMapping()
    public ResponseEntity<List<WorkAreaMemberDTO>> getWorkAreaMembers() {
        return ResponseEntity.ok(service.getWorkAreaMembers());
    }

    // *** UPDATE WORK AREA MEMBER ***
    @PutMapping("/{id}")
    public ResponseEntity<Void> updateWorkAreaMember(@PathVariable Integer id, @Valid @RequestBody CreateUpdateWorkAreaMemberDTO workAreaMemberDTO) {
        return service.updateWorkAreaMember(id, workAreaMemberDTO)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }

    // *** DELETE WORK AREA MEMBER
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWorkAreaMember(@PathVariable Integer id) {
        return service.deleteWorkAreaMember(id)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Void> membershipConflict() {
        return ResponseEntity.status(409).build();
    }

}
