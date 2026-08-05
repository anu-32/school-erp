package com.erp.school_erp.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.erp.school_erp.dto.StudentDTO;
import com.erp.school_erp.entity.Student;
import com.erp.school_erp.service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService service;
    
    @Autowired
    private StudentService studentService;

    public StudentController(StudentService service) {
        this.service = service;
    }

    // Create Student
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','SCHOOL_ADMIN')")
    @PostMapping
    public Student saveStudent(@Valid @RequestBody Student student) {
        return service.saveStudent(student);
    }

    // Get All Students
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','SCHOOL_ADMIN','TEACHER')")
    @GetMapping
    public List<Student> getAllStudents() {
        return service.getAllStudents();
    }

    // Get Student By Id
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','SCHOOL_ADMIN','TEACHER')")
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return service.getStudentById(id);
    }

    // Update Student
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','SCHOOL_ADMIN')")
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id,
                                 @RequestBody Student student) {
        return service.updateStudent(id, student);
    }

    // Delete Student
    @PreAuthorize("hasRole('SUPER_ADMIN')")
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {
        service.deleteStudent(id);
        return "Student Deleted Successfully";
    }

    // Pagination
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','SCHOOL_ADMIN','TEACHER')")
    @GetMapping("/page")
    public Page<Student> getStudents(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        return service.getStudents(page, size);
    }

    // Sorting
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','SCHOOL_ADMIN','TEACHER')")
    @GetMapping("/sort")
    public List<Student> sortStudents(
            @RequestParam String field) {

        return service.getStudentsSorted(field);
    }

    // Exact Search
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','SCHOOL_ADMIN','TEACHER')")
    @GetMapping("/name/{studentName}")
    public List<Student> getStudentByName(
            @PathVariable String studentName) {

        return service.getStudentByName(studentName);
    }

    // Search with Pagination
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','SCHOOL_ADMIN','TEACHER')")
    @GetMapping("/search")
    public Page<Student> searchStudents(
            @RequestParam String studentName,
            Pageable pageable) {

        return service.searchStudents(studentName, pageable);
    }

    // Student DTO
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','SCHOOL_ADMIN','TEACHER')")
    @GetMapping("/dto")
    public List<StudentDTO> getStudentDTOs() {
        return service.getAllStudentDTOs();
    }

    // Students by Parent
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','SCHOOL_ADMIN','PARENT')")
    @GetMapping("/parent/{parentId}")
    public List<Student> getStudentsByParentId(
            @PathVariable Long parentId) {

        return service.getStudentsByParentId(parentId);
    }
    @PutMapping("/{id}/deactivate")
    public ResponseEntity<?> deactivateStudent(@PathVariable Long id) {

        studentService.deactivateStudent(id);

        return ResponseEntity.ok(
                java.util.Map.of("message", "Student deactivated successfully")
        );
    }
}