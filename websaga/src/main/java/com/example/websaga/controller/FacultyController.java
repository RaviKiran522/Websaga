package com.example.websaga.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin/faculty")
public class FacultyController {

    @PostMapping
    public void createFaculty(){}

    @PostMapping("/bulk-upload")
    public void bulkUpload(){}
}
