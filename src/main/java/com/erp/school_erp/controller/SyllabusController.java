package com.erp.school_erp.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.erp.school_erp.entity.Syllabus;
import com.erp.school_erp.service.SyllabusService;

@RestController
@RequestMapping("/syllabus")
public class SyllabusController {

    private final SyllabusService service;

    public SyllabusController(SyllabusService service) {
        this.service = service;
    }

    @PostMapping
    public Syllabus saveSyllabus(@RequestBody Syllabus syllabus) {
        return service.saveSyllabus(syllabus);
    }

    @GetMapping
    public List<Syllabus> getAllSyllabus() {
        return service.getAllSyllabus();
    }

    @GetMapping("/{id}")
    public Syllabus getSyllabusById(@PathVariable Long id) {
        return service.getSyllabusById(id);
    }

    @PutMapping("/{id}")
    public Syllabus updateSyllabus(
            @PathVariable Long id,
            @RequestBody Syllabus syllabus) {

        return service.updateSyllabus(id, syllabus);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSyllabus(@PathVariable Long id) {

        service.deleteSyllabus(id);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/class/{classId}")
    public List<Syllabus> getSyllabusByClassId(
            @PathVariable Long classId) {

        return service.getSyllabusByClassId(classId);
    }
}