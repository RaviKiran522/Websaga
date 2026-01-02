package com.example.websaga.controller;


import com.example.websaga.modals.QuestionPaper;
import com.example.websaga.service.QuestionPaperService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/qp")
@CrossOrigin(origins = "http://localhost:5173", allowCredentials = "true")
public class QPController {

    private final QuestionPaperService qpService;

    public QPController(QuestionPaperService qpService) {
        this.qpService = qpService;
    }

    // GENERATE QP
    @PostMapping("/generate")
    public ResponseEntity<QuestionPaper> generateQP(
            @RequestParam Long programId,
            @RequestParam Long courseId,
            @RequestParam String assessmentType,
            @RequestParam LocalDate examDate,
            @RequestParam String regulation,
            @RequestParam int year,
            @RequestParam int semester,
            @RequestBody List<String> questions) {

        return ResponseEntity.ok(
                qpService.generateQP(
                        programId,
                        courseId,
                        assessmentType,
                        examDate,
                        regulation,
                        year,
                        semester,
                        questions
                )
        );
    }

    // PRINT QP
    @GetMapping("/{id}/print")
    public ResponseEntity<ByteArrayResource> printQP(@PathVariable Long id) throws Exception {

        QuestionPaper qp = qpService.getQP(id);
        Path path = Path.of(qp.getPdfPath());

        ByteArrayResource resource =
                new ByteArrayResource(Files.readAllBytes(path));

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=question-paper.pdf")
                .body(resource);
    }
}

