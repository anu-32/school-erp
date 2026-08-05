package com.erp.school_erp.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.erp.school_erp.entity.Assignment;
import com.erp.school_erp.entity.ClassRoom;
import com.erp.school_erp.entity.Subject;
import com.erp.school_erp.entity.Teacher;

@DataJpaTest
class AssignmentRepositoryTest {

    @Autowired
    private AssignmentRepository assignmentRepository;

    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private SubjectRepository subjectRepository;

    @Autowired
    private ClassRoomRepository classRoomRepository;

    @Test
    void saveAssignmentTest() {

        Teacher teacher = new Teacher();
        teacher.setTeacherName("Ramesh");
        teacher.setStatus("Active");
        teacher = teacherRepository.save(teacher);

        ClassRoom classRoom = new ClassRoom();
        classRoom.setClassName("Grade 6");
        classRoom.setSection("A");
        classRoom.setStatus("Active");
        classRoom = classRoomRepository.save(classRoom);

        Subject subject = new Subject();
        subject.setSubjectName("Mathematics");
        subject.setSubjectCode("M101");
        subject.setDescription("Mathematics Subject");
        subject.setStatus("Active");
        subject.setTeacher(teacher);
        subject.setClassRoom(classRoom);
        subject = subjectRepository.save(subject);

        Assignment assignment = new Assignment();
        assignment.setTitle("Algebra Assignment");
        assignment.setDescription("Solve exercises 1 to 10");
        assignment.setDueDate("2026-08-10");
        assignment.setStatus("Active");
        assignment.setTeacher(teacher);
        assignment.setSubject(subject);
        assignment.setClassRoom(classRoom);

        Assignment saved = assignmentRepository.save(assignment);

        assertNotNull(saved.getAssignmentId());
        assertEquals("Algebra Assignment", saved.getTitle());
    }

    @Test
    void findAssignmentByIdTest() {

        Teacher teacher = new Teacher();
        teacher.setTeacherName("Suresh");
        teacher.setStatus("Active");
        teacher = teacherRepository.save(teacher);

        ClassRoom classRoom = new ClassRoom();
        classRoom.setClassName("Grade 7");
        classRoom.setSection("B");
        classRoom.setStatus("Active");
        classRoom = classRoomRepository.save(classRoom);

        Subject subject = new Subject();
        subject.setSubjectName("Science");
        subject.setSubjectCode("S101");
        subject.setDescription("Science Subject");
        subject.setStatus("Active");
        subject.setTeacher(teacher);
        subject.setClassRoom(classRoom);
        subject = subjectRepository.save(subject);

        Assignment assignment = new Assignment();
        assignment.setTitle("Science Assignment");
        assignment.setDescription("Complete Chapter 2");
        assignment.setDueDate("2026-08-15");
        assignment.setStatus("Active");
        assignment.setTeacher(teacher);
        assignment.setSubject(subject);
        assignment.setClassRoom(classRoom);

        Assignment saved = assignmentRepository.save(assignment);

        Assignment result = assignmentRepository
                .findById(saved.getAssignmentId())
                .orElse(null);

        assertNotNull(result);
        assertEquals("Science Assignment", result.getTitle());
    }

    @Test
    void findAllAssignmentsTest() {

        List<Assignment> assignments = assignmentRepository.findAll();

        assertNotNull(assignments);
    }

    @Test
    void deleteAssignmentTest() {

        Teacher teacher = new Teacher();
        teacher.setTeacherName("Mahesh");
        teacher.setStatus("Active");
        teacher = teacherRepository.save(teacher);

        ClassRoom classRoom = new ClassRoom();
        classRoom.setClassName("Grade 8");
        classRoom.setSection("A");
        classRoom.setStatus("Active");
        classRoom = classRoomRepository.save(classRoom);

        Subject subject = new Subject();
        subject.setSubjectName("English");
        subject.setSubjectCode("E101");
        subject.setDescription("English Subject");
        subject.setStatus("Active");
        subject.setTeacher(teacher);
        subject.setClassRoom(classRoom);
        subject = subjectRepository.save(subject);

        Assignment assignment = new Assignment();
        assignment.setTitle("Essay Writing");
        assignment.setDescription("Write an essay");
        assignment.setDueDate("2026-08-20");
        assignment.setStatus("Active");
        assignment.setTeacher(teacher);
        assignment.setSubject(subject);
        assignment.setClassRoom(classRoom);

        Assignment saved = assignmentRepository.save(assignment);

        assignmentRepository.delete(saved);

        assertFalse(
                assignmentRepository.findById(saved.getAssignmentId()).isPresent());
    }
}