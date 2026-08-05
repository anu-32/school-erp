package com.erp.school_erp.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.erp.school_erp.entity.ClassRoom;
import com.erp.school_erp.entity.Subject;
import com.erp.school_erp.entity.Teacher;
import com.erp.school_erp.entity.Timetable;

@DataJpaTest
class TimetableRepositoryTest {

    @Autowired
    private TimetableRepository timetableRepository;

    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private SubjectRepository subjectRepository;

    @Autowired
    private ClassRoomRepository classRoomRepository;

    @Test
    void saveTimetableTest() {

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
        subject.setStatus("Active");
        subject.setTeacher(teacher);
        subject.setClassRoom(classRoom);
        subject = subjectRepository.save(subject);

        Timetable timetable = new Timetable();
        timetable.setDay("Monday");
        timetable.setPeriodTime("09:00-10:00");
        timetable.setRoomNumber("101");
        timetable.setStatus("Active");
        timetable.setTeacher(teacher);
        timetable.setSubject(subject);
        timetable.setClassRoom(classRoom);

        Timetable saved = timetableRepository.save(timetable);

        assertNotNull(saved.getTimetableId());
        assertEquals("Monday", saved.getDay());
    }

    @Test
    void findTimetableByIdTest() {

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
        subject.setStatus("Active");
        subject.setTeacher(teacher);
        subject.setClassRoom(classRoom);
        subject = subjectRepository.save(subject);

        Timetable timetable = new Timetable();
        timetable.setDay("Tuesday");
        timetable.setPeriodTime("10:00-11:00");
        timetable.setRoomNumber("102");
        timetable.setStatus("Active");
        timetable.setTeacher(teacher);
        timetable.setSubject(subject);
        timetable.setClassRoom(classRoom);

        Timetable saved = timetableRepository.save(timetable);

        Timetable result = timetableRepository
                .findById(saved.getTimetableId())
                .orElse(null);

        assertNotNull(result);
        assertEquals("Tuesday", result.getDay());
    }

    @Test
    void findByClassRoomClassIdTest() {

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
        subject.setSubjectName("Physics");
        subject.setSubjectCode("P101");
        subject.setStatus("Active");
        subject.setTeacher(teacher);
        subject.setClassRoom(classRoom);
        subject = subjectRepository.save(subject);

        Timetable timetable = new Timetable();
        timetable.setDay("Wednesday");
        timetable.setPeriodTime("11:00-12:00");
        timetable.setRoomNumber("103");
        timetable.setStatus("Active");
        timetable.setTeacher(teacher);
        timetable.setSubject(subject);
        timetable.setClassRoom(classRoom);

        timetableRepository.save(timetable);

        List<Timetable> list =
                timetableRepository.findByClassRoomClassId(
                        classRoom.getClassId());

        assertEquals(1, list.size());
        assertEquals("Wednesday", list.get(0).getDay());
    }

    @Test
    void findAllTimetablesTest() {

        List<Timetable> list = timetableRepository.findAll();

        assertNotNull(list);
    }

    @Test
    void deleteTimetableTest() {

        Teacher teacher = new Teacher();
        teacher.setTeacherName("Kiran");
        teacher.setStatus("Active");
        teacher = teacherRepository.save(teacher);

        ClassRoom classRoom = new ClassRoom();
        classRoom.setClassName("Grade 9");
        classRoom.setSection("C");
        classRoom.setStatus("Active");
        classRoom = classRoomRepository.save(classRoom);

        Subject subject = new Subject();
        subject.setSubjectName("English");
        subject.setSubjectCode("E101");
        subject.setStatus("Active");
        subject.setTeacher(teacher);
        subject.setClassRoom(classRoom);
        subject = subjectRepository.save(subject);

        Timetable timetable = new Timetable();
        timetable.setDay("Friday");
        timetable.setPeriodTime("02:00-03:00");
        timetable.setRoomNumber("104");
        timetable.setStatus("Active");
        timetable.setTeacher(teacher);
        timetable.setSubject(subject);
        timetable.setClassRoom(classRoom);

        Timetable saved = timetableRepository.save(timetable);

        timetableRepository.delete(saved);

        assertFalse(
                timetableRepository.findById(saved.getTimetableId()).isPresent());
    }
}