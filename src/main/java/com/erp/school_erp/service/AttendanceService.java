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

    public Attendance saveAttendance(Attendance attendance) {
        return repository.save(attendance);
    }

    public List<Attendance> getAllAttendance() {
        return repository.findAll();
    }

    public Attendance getAttendanceById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Attendance updateAttendance(Long id,
                                       Attendance attendance) {

        Attendance existingAttendance =
                repository.findById(id).orElse(null);

        if(existingAttendance != null) {

            existingAttendance.setAttendanceDate(
                    attendance.getAttendanceDate());

            existingAttendance.setStatus(
                    attendance.getStatus());

            existingAttendance.setStudent(
                    attendance.getStudent());

            return repository.save(existingAttendance);
        }

        return null;
    }

    public void deleteAttendance(Long id) {
        repository.deleteById(id);
    }
    public List<Attendance> getAttendanceByStudentId(Long studentId) {
        return repository.findByStudentStudentId(studentId);
    }
}