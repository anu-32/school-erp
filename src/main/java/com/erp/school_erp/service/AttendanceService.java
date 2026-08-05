package com.erp.school_erp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.erp.school_erp.entity.Attendance;
import com.erp.school_erp.repository.AttendanceRepository;

@Service
public class AttendanceService {

    private final AttendanceRepository repository;

    public AttendanceService(AttendanceRepository repository) {
        this.repository = repository;
    }

    // Save Attendance
    public Attendance saveAttendance(Attendance attendance) {
        return repository.save(attendance);
    }

    // Get All Attendance
    public List<Attendance> getAllAttendance() {
        return repository.findAll();
    }

    // Get Attendance By ID
    public Attendance getAttendanceById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Attendance not found"));
    }

    // Update Attendance
    public Attendance updateAttendance(Long id, Attendance attendance) {

        Attendance existingAttendance = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Attendance not found"));

        existingAttendance.setAttendanceDate(
                attendance.getAttendanceDate());

        existingAttendance.setStatus(
                attendance.getStatus());

        existingAttendance.setStudent(
                attendance.getStudent());

        return repository.save(existingAttendance);
    }

    // Delete Attendance
    public void deleteAttendance(Long id) {

        Attendance attendance = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Attendance not found"));

        repository.delete(attendance);
    }

    // Get Attendance By Student
    public List<Attendance> getAttendanceByStudentId(Long studentId) {
        return repository.findByStudentStudentId(studentId);
    }
}