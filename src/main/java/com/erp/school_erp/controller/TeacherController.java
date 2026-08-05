package com.erp.school_erp.controller;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.erp.school_erp.entity.Teacher;
import com.erp.school_erp.service.TeacherService;
import com.erp.school_erp.dto.TeacherDTO;

@RestController
@RequestMapping("/teachers")
public class TeacherController {

    private final TeacherService service;

    public TeacherController(TeacherService service) {
        this.service = service;
    }

    //@PreAuthorize("hasRole('TEACHER')")
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','SCHOOL_ADMIN')")
    @PostMapping
    public Teacher saveTeacher(@RequestBody Teacher teacher) {
        return service.saveTeacher(teacher);
    }

    @GetMapping
    public List<Teacher> getAllTeachers() {
        return service.getAllTeachers();
    }

    @GetMapping("/{id}")
    public Teacher getTeacherById(@PathVariable Long id) {
        return service.getTeacherById(id);
    }

    @PutMapping("/{id}")
    public Teacher updateTeacher(@PathVariable Long id,
                                 @RequestBody Teacher teacher) {
        return service.updateTeacher(id, teacher);
    }

    @DeleteMapping("/{id}")
    public String deleteTeacher(@PathVariable Long id) {
        service.deleteTeacher(id);
        return "Teacher Deleted Successfully";
    }
    @GetMapping("/name/{teacherName}")
    public List<Teacher> getTeacherByName(
            @PathVariable String teacherName) {

        return service.getTeacherByName(teacherName);
    }
    @GetMapping("/dto")
    public List<TeacherDTO> getTeacherDTOs() {
        return service.getAllTeacherDTOs();
    }
}