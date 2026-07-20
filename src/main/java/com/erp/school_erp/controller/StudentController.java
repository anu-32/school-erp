package com.erp.school_erp.controller;

import java.util.List;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.web.bind.annotation.*;

import com.erp.school_erp.entity.Student;
import com.erp.school_erp.service.StudentService;
import org.springframework.data.domain.Page;
import com.erp.school_erp.dto.StudentDTO;


@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @PostMapping
    public Student saveStudent(@Valid @RequestBody Student student) {
        return service.saveStudent(student);
    }
    @GetMapping
    public List<Student> getAllStudents() {
        return service.getAllStudents();
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return service.getStudentById(id);
    }

    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id,
                                 @RequestBody Student student) {
        return service.updateStudent(id, student);
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {
        service.deleteStudent(id);
        return "Student Deleted Successfully";
    }
    @GetMapping("/page")
    public Page<Student> getStudents(
            @RequestParam int page,
            @RequestParam int size) {

        return service.getStudents(page, size);
    }
    @GetMapping("/sort/{field}")
    public List<Student> sortStudents(
            @PathVariable String field) {

        return service.getStudentsSorted(field);
    }
    @GetMapping("/name/{studentName}")
    public List<Student> getStudentByName(
            @PathVariable String studentName) {

        return service.getStudentByName(studentName);
    }
    @GetMapping("/dto")
    public List<StudentDTO> getStudentDTOs() {
        return service.getAllStudentDTOs();
    }
    @GetMapping("/parent/{parentId}")
    public List<Student> getStudentsByParentId(
            @PathVariable Long parentId) {

        return service.getStudentsByParentId(parentId);
    }
}