package com.example.websaga.controller;

import com.example.websaga.modals.Program;
import com.example.websaga.service.ProgramService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/programs")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class ProgramController {

    private final ProgramService programService;

    public ProgramController(ProgramService programService) {
        this.programService = programService;
    }

    // Create Program
    @PostMapping
    public ResponseEntity<Program> createProgram(@RequestBody Program program) {
        return ResponseEntity.ok(programService.createProgram(program));
    }

    // Get All Programs
    @GetMapping
    public ResponseEntity<List<Program>> getAllPrograms() {
        return ResponseEntity.ok(programService.getAllPrograms());
    }

    // Get Program by ID
    @GetMapping("/{id}")
    public ResponseEntity<Program> getProgramById(@PathVariable Long id) {
        return ResponseEntity.ok(programService.getProgramById(id));
    }

    // Update Program
    @PutMapping("/{id}")
    public ResponseEntity<Program> updateProgram(
            @PathVariable Long id,
            @RequestBody Program program) {
        return ResponseEntity.ok(programService.updateProgram(id, program));
    }

    // Activate / Deactivate Program
    @PutMapping("/{id}/status")
    public ResponseEntity<String> changeStatus(@PathVariable Long id) {
        programService.changeStatus(id);
        return ResponseEntity.ok("Program status updated successfully");
    }
}
