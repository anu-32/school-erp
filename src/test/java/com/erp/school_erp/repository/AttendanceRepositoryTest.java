package com.erp.school_erp.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.erp.school_erp.entity.Attendance;
import com.erp.school_erp.entity.ClassRoom;
import com.erp.school_erp.entity.Parent;
import com.erp.school_erp.entity.Student;

@DataJpaTest
class AttendanceRepositoryTest {

    @Autowired
    private AttendanceRepository attendanceRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private ParentRepository parentRepository;

    @Autowired
    private ClassRoomRepository classRoomRepository;

    @Test
    void saveAttendanceTest() {

        Parent parent = new Parent();
        parent.setFatherName("Ramesh");
        parent.setEmail("parent1@gmail.com");
        parent = parentRepository.save(parent);

        ClassRoom classRoom = new ClassRoom();
        classRoom.setClassName("Grade 6");
        classRoom.setSection("A");
        classRoom.setStatus("ACTIVE");
        classRoom = classRoomRepository.save(classRoom);

        Student student = new Student();
        student.setStudentName("Rahul");
        student.setStatus("ACTIVE");
        student.setParent(parent);
        student.setClassRoom(classRoom);
        student = studentRepository.save(student);

        Attendance attendance = new Attendance();
        attendance.setAttendanceDate(LocalDate.parse("2026-07-27"));
        attendance.setStatus("PRESENT");
        attendance.setStudent(student);

        Attendance saved = attendanceRepository.save(attendance);

        assertNotNull(saved.getAttendanceId());
        assertEquals("PRESENT", saved.getStatus());
    }

    @Test
    void findAttendanceByIdTest() {

        Parent parent = new Parent();
        parent.setFatherName("Suresh");
        parent.setEmail("parent2@gmail.com");
        parent = parentRepository.save(parent);

        ClassRoom classRoom = new ClassRoom();
        classRoom.setClassName("Grade 7");
        classRoom.setSection("B");
        classRoom.setStatus("ACTIVE");
        classRoom = classRoomRepository.save(classRoom);

        Student student = new Student();
        student.setStudentName("Ajay");
        student.setStatus("ACTIVE");
        student.setParent(parent);
        student.setClassRoom(classRoom);
        student = studentRepository.save(student);

        Attendance attendance = new Attendance();
        attendance.setAttendanceDate(LocalDate.parse("2026-07-28"));
        attendance.setStatus("ABSENT");
        attendance.setStudent(student);

        Attendance saved = attendanceRepository.save(attendance);

        Attendance result = attendanceRepository
                .findById(saved.getAttendanceId())
                .orElse(null);

        assertNotNull(result);
        assertEquals("ABSENT", result.getStatus());
    }

    @Test
    void findByStudentStudentIdTest() {

        Parent parent = new Parent();
        parent.setFatherName("Mahesh");
        parent.setEmail("parent3@gmail.com");
        parent = parentRepository.save(parent);

        ClassRoom classRoom = new ClassRoom();
        classRoom.setClassName("Grade 8");
        classRoom.setSection("A");
        classRoom.setStatus("ACTIVE");
        classRoom = classRoomRepository.save(classRoom);

        Student student = new Student();
        student.setStudentName("Kiran");
        student.setStatus("ACTIVE");
        student.setParent(parent);
        student.setClassRoom(classRoom);
        student = studentRepository.save(student);

        Attendance attendance = new Attendance();
        attendance.setAttendanceDate(LocalDate.parse("2026-07-29"));
        attendance.setStatus("PRESENT");
        attendance.setStudent(student);

        attendanceRepository.save(attendance);

        List<Attendance> attendanceList =
                attendanceRepository.findByStudentStudentId(student.getStudentId());

        assertEquals(1, attendanceList.size());
        assertEquals("PRESENT", attendanceList.get(0).getStatus());
    }

    @Test
    void countByStatusTest() {

        Parent parent = new Parent();
        parent.setFatherName("Prasad");
        parent.setEmail("parent4@gmail.com");
        parent = parentRepository.save(parent);

        ClassRoom classRoom = new ClassRoom();
        classRoom.setClassName("Grade 9");
        classRoom.setSection("A");
        classRoom.setStatus("ACTIVE");
        classRoom = classRoomRepository.save(classRoom);

        Student student = new Student();
        student.setStudentName("Vijay");
        student.setStatus("ACTIVE");
        student.setParent(parent);
        student.setClassRoom(classRoom);
        student = studentRepository.save(student);

        Attendance attendance = new Attendance();
        attendance.setAttendanceDate(LocalDate.parse("2026-07-30"));
        attendance.setStatus("PRESENT");
        attendance.setStudent(student);

        attendanceRepository.save(attendance);

        long count = attendanceRepository.countByStatus("PRESENT");

        assertEquals(1, count);
    }

    @Test
    void deleteAttendanceTest() {

        Parent parent = new Parent();
        parent.setFatherName("Naresh");
        parent.setEmail("parent5@gmail.com");
        parent = parentRepository.save(parent);

        ClassRoom classRoom = new ClassRoom();
        classRoom.setClassName("Grade 10");
        classRoom.setSection("C");
        classRoom.setStatus("ACTIVE");
        classRoom = classRoomRepository.save(classRoom);

        Student student = new Student();
        student.setStudentName("Arun");
        student.setStatus("ACTIVE");
        student.setParent(parent);
        student.setClassRoom(classRoom);
        student = studentRepository.save(student);

        Attendance attendance = new Attendance();
        attendance.setAttendanceDate(LocalDate.parse("2026-07-28"));
        attendance.setStatus("ABSENT");
        attendance.setStudent(student);

        Attendance saved = attendanceRepository.save(attendance);

        attendanceRepository.delete(saved);

        assertFalse(attendanceRepository.findById(saved.getAttendanceId()).isPresent());
    }
}