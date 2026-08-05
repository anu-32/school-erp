package com.erp.school_erp.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.erp.school_erp.entity.ClassRoom;
import com.erp.school_erp.entity.Subject;
import com.erp.school_erp.entity.Teacher;

@DataJpaTest
class SubjectRepositoryTest {

    @Autowired
    private SubjectRepository subjectRepository;

    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private ClassRoomRepository classRoomRepository;

    @Test
    void saveSubjectTest() {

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
        subject.setSubjectCode("MATH101");
        subject.setDescription("Math Subject");
        subject.setStatus("Active");
        subject.setTeacher(teacher);
        subject.setClassRoom(classRoom);

        Subject savedSubject = subjectRepository.save(subject);

        assertNotNull(savedSubject.getSubjectId());
        assertEquals("Mathematics", savedSubject.getSubjectName());
    }

    @Test
    void findBySubjectNameTest() {

        Teacher teacher = new Teacher();
        teacher.setTeacherName("Ramesh");
        teacher.setStatus("Active");
        teacher = teacherRepository.save(teacher);

        ClassRoom classRoom = new ClassRoom();
        classRoom.setClassName("Grade 7");
        classRoom.setSection("A");
        classRoom.setStatus("Active");
        classRoom = classRoomRepository.save(classRoom);

        Subject subject = new Subject();
        subject.setSubjectName("Science");
        subject.setSubjectCode("SCI101");
        subject.setStatus("Active");
        subject.setTeacher(teacher);
        subject.setClassRoom(classRoom);

        subjectRepository.save(subject);

        List<Subject> subjects =
                subjectRepository.findBySubjectName("Science");

        assertEquals(1, subjects.size());
        assertEquals("Science", subjects.get(0).getSubjectName());
    }

    @Test
    void findByTeacherTeacherIdTest() {

        Teacher teacher = new Teacher();
        teacher.setTeacherName("Suresh");
        teacher.setStatus("Active");
        teacher = teacherRepository.save(teacher);

        ClassRoom classRoom = new ClassRoom();
        classRoom.setClassName("Grade 8");
        classRoom.setSection("B");
        classRoom.setStatus("Active");
        classRoom = classRoomRepository.save(classRoom);

        Subject subject = new Subject();
        subject.setSubjectName("Physics");
        subject.setSubjectCode("PHY101");
        subject.setStatus("Active");
        subject.setTeacher(teacher);
        subject.setClassRoom(classRoom);

        subjectRepository.save(subject);

        List<Subject> subjects =
                subjectRepository.findByTeacherTeacherId(
                        teacher.getTeacherId());

        assertEquals(1, subjects.size());
        assertEquals("Physics", subjects.get(0).getSubjectName());
    }

    @Test
    void findByClassRoomClassIdTest() {

        Teacher teacher = new Teacher();
        teacher.setTeacherName("Mahesh");
        teacher.setStatus("Active");
        teacher = teacherRepository.save(teacher);

        ClassRoom classRoom = new ClassRoom();
        classRoom.setClassName("Grade 9");
        classRoom.setSection("C");
        classRoom.setStatus("Active");
        classRoom = classRoomRepository.save(classRoom);

        Subject subject = new Subject();
        subject.setSubjectName("Chemistry");
        subject.setSubjectCode("CHE101");
        subject.setStatus("Active");
        subject.setTeacher(teacher);
        subject.setClassRoom(classRoom);

        subjectRepository.save(subject);

        List<Subject> subjects =
                subjectRepository.findByClassRoomClassId(
                        classRoom.getClassId());

        assertEquals(1, subjects.size());
        assertEquals("Chemistry", subjects.get(0).getSubjectName());
    }

    @Test
    void deleteSubjectTest() {

        Teacher teacher = new Teacher();
        teacher.setTeacherName("Kiran");
        teacher.setStatus("Active");
        teacher = teacherRepository.save(teacher);

        ClassRoom classRoom = new ClassRoom();
        classRoom.setClassName("Grade 10");
        classRoom.setSection("A");
        classRoom.setStatus("Active");
        classRoom = classRoomRepository.save(classRoom);

        Subject subject = new Subject();
        subject.setSubjectName("English");
        subject.setSubjectCode("ENG101");
        subject.setStatus("Active");
        subject.setTeacher(teacher);
        subject.setClassRoom(classRoom);

        Subject savedSubject = subjectRepository.save(subject);

        subjectRepository.delete(savedSubject);

        assertFalse(subjectRepository.findById(
                savedSubject.getSubjectId()).isPresent());
    }
}