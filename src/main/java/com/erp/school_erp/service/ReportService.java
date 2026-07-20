package com.erp.school_erp.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.erp.school_erp.repository.ClassRoomRepository;
import com.erp.school_erp.repository.ParentRepository;
import com.erp.school_erp.repository.StudentRepository;
import com.erp.school_erp.repository.TeacherRepository;

@Service
public class ReportService {

    private final StudentRepository studentRepository;
    private final TeacherRepository teacherRepository;
    private final ParentRepository parentRepository;
    private final ClassRoomRepository classRoomRepository;

    public ReportService(StudentRepository studentRepository,
                         TeacherRepository teacherRepository,
                         ParentRepository parentRepository,
                         ClassRoomRepository classRoomRepository) {

        this.studentRepository = studentRepository;
        this.teacherRepository = teacherRepository;
        this.parentRepository = parentRepository;
        this.classRoomRepository = classRoomRepository;
    }

    public Map<String, Long> getDashboardReport() {

        Map<String, Long> report = new HashMap<>();

        report.put("totalStudents", studentRepository.count());
        report.put("totalTeachers", teacherRepository.count());
        report.put("totalParents", parentRepository.count());
        report.put("totalClasses", classRoomRepository.count());

        return report;
    }
}