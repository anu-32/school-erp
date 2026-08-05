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

import com.erp.school_erp.entity.Syllabus;
import com.erp.school_erp.repository.SyllabusRepository;

public class SyllabusServiceTest {

    @Mock
    private SyllabusRepository repository;

    @InjectMocks
    private SyllabusService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetSyllabusById() {

        Syllabus syllabus = new Syllabus();
        syllabus.setSyllabusId(1L);
        syllabus.setTitle("Mathematics");

        when(repository.findById(1L))
                .thenReturn(Optional.of(syllabus));

        Syllabus result = service.getSyllabusById(1L);

        assertEquals(1L, result.getSyllabusId());
        assertEquals("Mathematics", result.getTitle());
    }

    @Test
    void testSaveSyllabus() {

        Syllabus syllabus = new Syllabus();
        syllabus.setTitle("Science");

        when(repository.save(syllabus))
                .thenReturn(syllabus);

        Syllabus result = service.saveSyllabus(syllabus);

        assertEquals("Science", result.getTitle());
    }

    @Test
    void testGetAllSyllabus() {

        Syllabus syllabus1 = new Syllabus();
        syllabus1.setSyllabusId(1L);

        Syllabus syllabus2 = new Syllabus();
        syllabus2.setSyllabusId(2L);

        when(repository.findAll())
                .thenReturn(List.of(syllabus1, syllabus2));

        List<Syllabus> syllabusList =
                service.getAllSyllabus();

        assertEquals(2, syllabusList.size());
    }

    @Test
    void testDeleteSyllabus() {

        service.deleteSyllabus(1L);

        verify(repository, times(1))
                .deleteById(1L);
    }
}