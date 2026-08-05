package com.erp.school_erp.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.erp.school_erp.entity.Subject;
import com.erp.school_erp.service.SubjectService;
import com.erp.school_erp.dto.SubjectDTO;
@RestController
@RequestMapping("/subjects")
public class SubjectController {

    private final SubjectService service;

    public SubjectController(SubjectService service) {
        this.service = service;
    }

    @PostMapping
    public Subject saveSubject(@RequestBody Subject subject) {
        return service.saveSubject(subject);
    }

    @GetMapping
    public List<Subject> getAllSubjects() {
        return service.getAllSubjects();
    }

    @GetMapping("/{id}")
    public Subject getSubjectById(@PathVariable Long id) {
        return service.getSubjectById(id);
    }

    @PutMapping("/{id}")
    public Subject updateSubject(@PathVariable Long id,
                                 @RequestBody Subject subject) {
        return service.updateSubject(id, subject);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSubject(@PathVariable Long id) {

        service.deleteSubject(id);

        return ResponseEntity.noContent().build();
    }
    @GetMapping("/name/{subjectName}")
    public List<Subject> getSubjectByName(
            @PathVariable String subjectName) {

        return service.getSubjectByName(subjectName);
    }
    @GetMapping("/dto")
    public List<SubjectDTO> getSubjectDTOs() {
        return service.getAllSubjectDTOs();
    }
    @GetMapping("/class/{classId}")
    public List<Subject> getSubjectsByClassId(
            @PathVariable Long classId) {

        return service.getSubjectsByClassId(classId);
    }    
}