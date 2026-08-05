package com.erp.school_erp.service;

import org.springframework.stereotype.Service;

import com.erp.school_erp.dto.DashboardDTO;
import com.erp.school_erp.repository.AttendanceRepository;
import com.erp.school_erp.repository.ClassRoomRepository;
import com.erp.school_erp.repository.FeeRepository;
import com.erp.school_erp.repository.ParentRepository;
import com.erp.school_erp.repository.StudentRepository;
import com.erp.school_erp.repository.TeacherRepository;

@Service
public class DashboardService {

    private final StudentRepository studentRepository;
    private final TeacherRepository teacherRepository;
    private final ParentRepository parentRepository;
    private final ClassRoomRepository classRoomRepository;
    private final AttendanceRepository attendanceRepository;
    private final FeeRepository feeRepository;

    public DashboardService(
            StudentRepository studentRepository,
            TeacherRepository teacherRepository,
            ParentRepository parentRepository,
            ClassRoomRepository classRoomRepository,
            AttendanceRepository attendanceRepository,
            FeeRepository feeRepository) {

        this.studentRepository = studentRepository;
        this.teacherRepository = teacherRepository;
        this.parentRepository = parentRepository;
        this.classRoomRepository = classRoomRepository;
        this.attendanceRepository = attendanceRepository;
        this.feeRepository = feeRepository;
    }

    public DashboardDTO getDashboardData() {

        DashboardDTO dashboard = new DashboardDTO();

        dashboard.setTotalStudents(
                studentRepository.count());

        dashboard.setTotalTeachers(
                teacherRepository.count());

        dashboard.setTotalParents(
                parentRepository.count());

        dashboard.setTotalClasses(
                classRoomRepository.count());

        dashboard.setTodaysAttendance(
                attendanceRepository.count());

        dashboard.setFeeCollectionSummary(
                feeRepository.countByPaymentStatus("PAID"));

        dashboard.setPendingFees(
                feeRepository.countByPaymentStatus("PENDING"));

        return dashboard;
    }

}