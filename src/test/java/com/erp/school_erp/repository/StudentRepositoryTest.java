package com.erp.school_erp.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import com.erp.school_erp.entity.Parent;
import com.erp.school_erp.entity.Student;


@DataJpaTest
class StudentRepositoryTest {


    @Autowired
    private StudentRepository studentRepository;



    @Autowired
    private ParentRepository parentRepository;



    @Test
    void saveStudentTest() {


        Student student = new Student();

        student.setStudentName("Ravi");
        student.setGender("Male");
        student.setStatus("Active");


        Student savedStudent =
                studentRepository.save(student);



        assertNotNull(savedStudent.getStudentId());

        assertEquals("Ravi",
                savedStudent.getStudentName());

    }




    @Test
    void findStudentByIdTest() {


        Student student = new Student();

        student.setStudentName("Anil");
        student.setStatus("Active");


        Student savedStudent =
                studentRepository.save(student);



        Student result =
                studentRepository
                .findById(savedStudent.getStudentId())
                .orElse(null);



        assertNotNull(result);

        assertEquals("Anil",
                result.getStudentName());

    }




    @Test
    void findByStudentNameTest() {


        Student student = new Student();

        student.setStudentName("Kiran");
        student.setStatus("Active");


        studentRepository.save(student);



        List<Student> result =
                studentRepository
                .findByStudentName("Kiran");



        assertEquals(1,
                result.size());

        assertEquals("Kiran",
                result.get(0).getStudentName());

    }





    @Test
    void findByStudentNameContainingIgnoreCaseTest() {


        Student student = new Student();

        student.setStudentName("Rahul Kumar");
        student.setStatus("Active");


        studentRepository.save(student);



        Page<Student> result =
                studentRepository
                .findByStudentNameContainingIgnoreCase(
                        "rahul",
                        PageRequest.of(0, 10));



        assertEquals(1,
                result.getTotalElements());

        assertEquals("Rahul Kumar",
                result.getContent()
                .get(0)
                .getStudentName());

    }





    @Test
    void findByParentParentIdTest() {


        Parent parent = new Parent();

        parent.setFatherName("Ramesh");

        Parent savedParent =
                parentRepository.save(parent);



        Student student = new Student();

        student.setStudentName("Suresh");
        student.setStatus("Active");
        student.setParent(savedParent);



        studentRepository.save(student);



        List<Student> result =
                studentRepository
                .findByParentParentId(
                        savedParent.getParentId());



        assertEquals(1,
                result.size());

        assertEquals("Suresh",
                result.get(0).getStudentName());

    }

}