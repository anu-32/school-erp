package com.erp.school_erp.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.erp.school_erp.entity.Student;
import com.erp.school_erp.repository.StudentRepository;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;

public class StudentSeviceTest {

    @Mock
    private StudentRepository repository;

    @InjectMocks
    private StudentService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetStudentById() {

        Student student = new Student();
        student.setStudentId(1L);
        student.setStudentName("Anusha");

        when(repository.findById(1L))
                .thenReturn(Optional.of(student));

        Student result = service.getStudentById(1L);

        assertEquals(1L, result.getStudentId());
        assertEquals("Anusha", result.getStudentName());
    }
    
    @Test
    void testSaveStudent() {

        Student student = new Student();
        student.setStudentName("Anusha");

        when(repository.save(student))
                .thenReturn(student);

        Student result = service.saveStudent(student);

        assertEquals("Anusha",
                result.getStudentName());
    }
    @Test
    void testGetAllStudents() {

        Student student1 = new Student();
        student1.setStudentId(1L);
        student1.setStudentName("Anusha");

        Student student2 = new Student();
        student2.setStudentId(2L);
        student2.setStudentName("Ravi");

        when(repository.findAll())
                .thenReturn(List.of(student1, student2));

        List<Student> students = service.getAllStudents();

        assertEquals(2, students.size());
    }
    @Test
    void testDeleteStudent() {

        service.deleteStudent(1L);

        verify(repository, times(1))
                .deleteById(1L);
    }
}