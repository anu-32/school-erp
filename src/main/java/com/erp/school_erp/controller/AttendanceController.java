package com.erp.school_erp.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.erp.school_erp.entity.Attendance;
import com.erp.school_erp.service.AttendanceService;

@RestController
@RequestMapping("/attendance")
public class AttendanceController {

    private final AttendanceService service;

    public AttendanceController(AttendanceService service) {
        this.service = service;
    }

    // Save Attendance
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','SCHOOL_ADMIN','TEACHER')")
    @PostMapping
    public Attendance saveAttendance(@RequestBody Attendance attendance) {
        return service.saveAttendance(attendance);
    }

    // Get All Attendance
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','SCHOOL_ADMIN','TEACHER')")
    @GetMapping
    public List<Attendance> getAllAttendance() {
        return service.getAllAttendance();
    }

    // Get Attendance By ID
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','SCHOOL_ADMIN','TEACHER')")
    @GetMapping("/{id}")
    public Attendance getAttendanceById(@PathVariable Long id) {
        return service.getAttendanceById(id);
    }

    // Update Attendance
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','SCHOOL_ADMIN','TEACHER')")
    @PutMapping("/{id}")
    public Attendance updateAttendance(
            @PathVariable Long id,
            @RequestBody Attendance attendance) {

        return service.updateAttendance(id, attendance);
    }

    // Delete Attendance
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','SCHOOL_ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteAttendance(@PathVariable Long id) {

        service.deleteAttendance(id);

        return ResponseEntity.ok(
            Map.of("message", "Attendance Deleted Successfully")
        );
    }

    // Get Attendance By Student
    @PreAuthorize("hasAnyRole('SUPER_ADMIN','SCHOOL_ADMIN','TEACHER','PARENT','STUDENT')")
    @GetMapping("/student/{studentId}")
    public List<Attendance> getAttendanceByStudentId(
            @PathVariable Long studentId) {

        return service.getAttendanceByStudentId(studentId);
    }
}