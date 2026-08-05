package com.erp.school_erp.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.*;

import com.erp.school_erp.entity.Attendance;
import com.erp.school_erp.entity.Fee;
import com.erp.school_erp.entity.Parent;
import com.erp.school_erp.entity.Student;
import com.erp.school_erp.entity.Teacher;
import com.erp.school_erp.service.ReportService;


@RestController
@RequestMapping("/reports")
public class ReportController {


    private final ReportService service;


    public ReportController(ReportService service) {

        this.service = service;
    }



    // ===============================
    // Super Admin Dashboard
    // ===============================

    @GetMapping("/super-admin-dashboard")
    public Map<String, Long> getSuperAdminDashboard() {

        return service.getSuperAdminDashboard();
    }



    // ===============================
    // Dashboard Report
    // ===============================

    @GetMapping("/dashboard")
    public Map<String, Long> getDashboardReport() {

        return service.getDashboardReport();
    }



    // Student Report

    @GetMapping("/students")
    public List<Student> getStudentReport() {

        return service.getStudentReport();
    }



    // Teacher Report

    @GetMapping("/teachers")
    public List<Teacher> getTeacherReport() {

        return service.getTeacherReport();
    }



    // Parent Report

    @GetMapping("/parents")
    public List<Parent> getParentReport() {

        return service.getParentReport();
    }



    // Attendance Report

    @GetMapping("/attendance")
    public List<Attendance> getAttendanceReport() {

        return service.getAttendanceReport();
    }



    // Fee Collection Report

    @GetMapping("/fees")
    public List<Fee> getFeeReport() {

        return service.getFeeReport();
    }



    // Pending Fee Report

    @GetMapping("/fees/pending")
    public List<Fee> getPendingFeeReport() {

        return service.getPendingFeeReport();
    }



    // Class Wise Student Report

    @GetMapping("/students/class/{classId}")
    public List<Student> getClassWiseStudentReport(
            @PathVariable Long classId) {

        return service.getClassWiseStudentReport(classId);
    }

}