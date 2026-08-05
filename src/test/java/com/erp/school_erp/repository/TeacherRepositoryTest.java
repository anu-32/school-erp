package com.erp.school_erp.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.erp.school_erp.entity.Teacher;

@DataJpaTest
class TeacherRepositoryTest {

    @Autowired
    private TeacherRepository teacherRepository;

    @Test
    void saveTeacherTest() {

        Teacher teacher = new Teacher();

        teacher.setTeacherName("Ramesh");
        teacher.setMobile("9876543210");
        teacher.setEmail("ramesh@gmail.com");
        teacher.setQualification("M.Tech");
        teacher.setExperience(8);
        teacher.setStatus("Active");

        Teacher savedTeacher = teacherRepository.save(teacher);

        assertNotNull(savedTeacher.getTeacherId());
        assertEquals("Ramesh", savedTeacher.getTeacherName());
        assertEquals("Active", savedTeacher.getStatus());
    }

    @Test
    void findTeacherByIdTest() {

        Teacher teacher = new Teacher();

        teacher.setTeacherName("Suresh");
        teacher.setMobile("9876543211");
        teacher.setEmail("suresh@gmail.com");
        teacher.setQualification("M.Sc");
        teacher.setExperience(5);
        teacher.setStatus("Active");

        Teacher savedTeacher = teacherRepository.save(teacher);

        Teacher result = teacherRepository
                .findById(savedTeacher.getTeacherId())
                .orElse(null);

        assertNotNull(result);
        assertEquals("Suresh", result.getTeacherName());
    }

    @Test
    void findByTeacherNameTest() {

        Teacher teacher = new Teacher();

        teacher.setTeacherName("Lakshmi");
        teacher.setMobile("9876543212");
        teacher.setEmail("lakshmi@gmail.com");
        teacher.setQualification("B.Ed");
        teacher.setExperience(10);
        teacher.setStatus("Active");

        teacherRepository.save(teacher);

        List<Teacher> result =
                teacherRepository.findByTeacherName("Lakshmi");

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Lakshmi",
                result.get(0).getTeacherName());
    }
}