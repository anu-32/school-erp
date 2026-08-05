package com.erp.school_erp.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.erp.school_erp.entity.Subject;
import com.erp.school_erp.repository.SubjectRepository;

public class SubjectServiceTest {

    @Mock
    private SubjectRepository repository;

    @InjectMocks
    private SubjectService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetSubjectById() {

        Subject subject = new Subject();
        subject.setSubjectId(1L);
        subject.setSubjectName("Mathematics");

        when(repository.findById(1L))
                .thenReturn(Optional.of(subject));

        Subject result = service.getSubjectById(1L);

        assertEquals(1L, result.getSubjectId());
        assertEquals("Mathematics", result.getSubjectName());
    }

    @Test
    void testSaveSubject() {

        Subject subject = new Subject();
        subject.setSubjectName("Science");

        when(repository.save(subject))
                .thenReturn(subject);

        Subject result = service.saveSubject(subject);

        assertEquals("Science", result.getSubjectName());
    }

    @Test
    void testGetAllSubjects() {

        Subject subject1 = new Subject();
        subject1.setSubjectId(1L);
        subject1.setSubjectName("Maths");

        Subject subject2 = new Subject();
        subject2.setSubjectId(2L);
        subject2.setSubjectName("Science");

        when(repository.findAll())
                .thenReturn(List.of(subject1, subject2));

        List<Subject> subjects = service.getAllSubjects();

        assertEquals(2, subjects.size());
    }

    @Test
    void testDeleteSubject() {

        service.deleteSubject(1L);

        verify(repository, times(1))
                .deleteById(1L);
    }
}