package com.erp.school_erp.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.erp.school_erp.entity.Attendance;
import com.erp.school_erp.entity.Fee;
import com.erp.school_erp.entity.Parent;
import com.erp.school_erp.entity.Student;
import com.erp.school_erp.entity.Teacher;
import com.erp.school_erp.repository.AttendanceRepository;
import com.erp.school_erp.repository.ClassRoomRepository;
import com.erp.school_erp.repository.FeeRepository;
import com.erp.school_erp.repository.ParentRepository;
import com.erp.school_erp.repository.StudentRepository;
import com.erp.school_erp.repository.SubjectRepository;
import com.erp.school_erp.repository.TeacherRepository;

import com.erp.school_erp.repository.UserRepository;
import com.erp.school_erp.repository.SchoolRepository;

@Service
public class ReportService {

    private final StudentRepository studentRepository;
    private final TeacherRepository teacherRepository;
    private final ParentRepository parentRepository;
    private final AttendanceRepository attendanceRepository;
    private final FeeRepository feeRepository;
    private final ClassRoomRepository classRoomRepository;
    private final SubjectRepository subjectRepository;
    private final SchoolRepository schoolRepository;
    private final UserRepository userRepository;

    public ReportService(
            StudentRepository studentRepository,
            TeacherRepository teacherRepository,
            ParentRepository parentRepository,
            AttendanceRepository attendanceRepository,
            FeeRepository feeRepository,
            ClassRoomRepository classRoomRepository,
            SubjectRepository subjectRepository,
            SchoolRepository schoolRepository,
            UserRepository userRepository) {

        this.studentRepository = studentRepository;
        this.teacherRepository = teacherRepository;
        this.parentRepository = parentRepository;
        this.attendanceRepository = attendanceRepository;
        this.feeRepository = feeRepository;
        this.classRoomRepository = classRoomRepository;
        this.subjectRepository = subjectRepository;
        this.schoolRepository = schoolRepository;
        this.userRepository = userRepository;
    }

    // Dashboard Report
    public Map<String, Long> getDashboardReport() {

        Map<String, Long> report = new HashMap<>();

        report.put("totalStudents", studentRepository.count());
        report.put("totalTeachers", teacherRepository.count());
        report.put("totalParents", parentRepository.count());
        report.put("totalClasses", classRoomRepository.count());
        report.put("totalSubjects", subjectRepository.count());
        report.put("totalFees", feeRepository.count());
        report.put("paidFees", feeRepository.countByPaymentStatus("PAID"));
        report.put("pendingFees", feeRepository.countByPaymentStatus("PENDING"));

        return report;
    }

    // Student Report
    public List<Student> getStudentReport() {
        return studentRepository.findAll();
    }

    // Teacher Report
    public List<Teacher> getTeacherReport() {
        return teacherRepository.findAll();
    }

    // Parent Report
    public List<Parent> getParentReport() {
        return parentRepository.findAll();
    }

    // Attendance Report
    public List<Attendance> getAttendanceReport() {
        return attendanceRepository.findAll();
    }

    // Fee Collection Report
    public List<Fee> getFeeReport() {
        return feeRepository.findAll();
    }

    // Pending Fee Report
    public List<Fee> getPendingFeeReport() {
        return feeRepository.findByPaymentStatus("PENDING");
    }

    // Class-wise Student Report
    public List<Student> getClassWiseStudentReport(Long classId) {
        return studentRepository.findByClassRoomClassId(classId);
    }
 // Super Admin Dashboard Report

    public Map<String, Long> getSuperAdminDashboard() {

        Map<String, Long> dashboard = new HashMap<>();


        dashboard.put(
            "totalSchools",
            schoolRepository.count()
        );


        dashboard.put(
            "activeSchools",
            schoolRepository.findByStatus("ACTIVE").stream().count()
        );


        dashboard.put(
            "inactiveSchools",
            schoolRepository.findByStatus("INACTIVE").stream().count()
        );


        dashboard.put(
            "totalSchoolAdmins",
            userRepository.findAll()
                .stream()
                .filter(user -> 
                    user.getRole()
                    .getName()
                    .equals("SCHOOL_ADMIN"))
                .count()
        );


        return dashboard;
    }

}