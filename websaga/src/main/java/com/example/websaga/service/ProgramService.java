package com.example.websaga.service;

import com.example.websaga.modals.Program;
import com.example.websaga.repository.ProgramRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProgramService {

    private final ProgramRepository programRepository;

    public ProgramService(ProgramRepository programRepository) {
        this.programRepository = programRepository;
    }

    // Create Program
    public Program createProgram(Program program) {
        return programRepository.save(program);
    }

    // Get All Programs
    public List<Program> getAllPrograms() {
        return programRepository.findAll();
    }

    // Get Program by ID
    public Program getProgramById(Long id) {
        return programRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Program not found"));
    }

    // Update Program
    public Program updateProgram(Long id, Program updatedProgram) {
        Program program = getProgramById(id);
        program.setName(updatedProgram.getName());
        return programRepository.save(program);
    }

    // Activate / Deactivate Program
    public void changeStatus(Long id) {
        Program program = getProgramById(id);
        program.setActive(!program.isActive());
        programRepository.save(program);
    }
}
