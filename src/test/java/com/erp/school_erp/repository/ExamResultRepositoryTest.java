package com.erp.school_erp.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.erp.school_erp.entity.ClassRoom;
import com.erp.school_erp.entity.ExamResult;
import com.erp.school_erp.entity.Student;
import com.erp.school_erp.entity.Subject;
import com.erp.school_erp.entity.Teacher;

@DataJpaTest
class ExamResultRepositoryTest {

    @Autowired
    private ExamResultRepository examResultRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private SubjectRepository subjectRepository;

    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private ClassRoomRepository classRoomRepository;

    @Test
    void saveExamResultTest() {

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
        subject.setDescription("Math Subject");
        subject.setStatus("Active");
        subject.setTeacher(teacher);
        subject.setClassRoom(classRoom);
        subject = subjectRepository.save(subject);

        Student student = new Student();
        student.setStudentName("Anil");
        student.setGender("Male");
        student.setStatus("Active");
        student.setClassRoom(classRoom);
        student = studentRepository.save(student);

        ExamResult result = new ExamResult();
        result.setExamName("Mid Exam");
        result.setMarks(90.0);
        result.setGrade("A");
        result.setStatus("Pass");
        result.setStudent(student);
        result.setSubject(subject);

        ExamResult saved = examResultRepository.save(result);

        assertNotNull(saved.getResultId());
        assertEquals("Mid Exam", saved.getExamName());
    }

    @Test
    void findExamResultByIdTest() {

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

        Student student = new Student();
        student.setStudentName("Rahul");
        student.setGender("Male");
        student.setStatus("Active");
        student.setClassRoom(classRoom);
        student = studentRepository.save(student);

        ExamResult result = new ExamResult();
        result.setExamName("Quarterly");
        result.setMarks(85.0);
        result.setGrade("B+");
        result.setStatus("Pass");
        result.setStudent(student);
        result.setSubject(subject);

        ExamResult saved = examResultRepository.save(result);

        ExamResult found = examResultRepository
                .findById(saved.getResultId())
                .orElse(null);

        assertNotNull(found);
        assertEquals("Quarterly", found.getExamName());
    }

    @Test
    void findAllExamResultsTest() {

        List<ExamResult> results = examResultRepository.findAll();

        assertNotNull(results);
    }

    @Test
    void deleteExamResultTest() {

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

        Student student = new Student();
        student.setStudentName("Kiran");
        student.setGender("Male");
        student.setStatus("Active");
        student.setClassRoom(classRoom);
        student = studentRepository.save(student);

        ExamResult result = new ExamResult();
        result.setExamName("Final");
        result.setMarks(95.0);
        result.setGrade("A+");
        result.setStatus("Pass");
        result.setStudent(student);
        result.setSubject(subject);

        ExamResult saved = examResultRepository.save(result);

        examResultRepository.delete(saved);

        assertFalse(examResultRepository.findById(saved.getResultId()).isPresent());
    }
}