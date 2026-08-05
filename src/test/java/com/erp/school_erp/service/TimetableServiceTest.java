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

import com.erp.school_erp.entity.Timetable;
import com.erp.school_erp.repository.TimetableRepository;

public class TimetableServiceTest {

    @Mock
    private TimetableRepository repository;

    @InjectMocks
    private TimetableService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetTimetableById() {

        Timetable timetable = new Timetable();
        timetable.setTimetableId(1L);
        timetable.setDay("Monday");

        when(repository.findById(1L))
                .thenReturn(Optional.of(timetable));

        Timetable result = service.getTimetableById(1L);

        assertEquals(1L, result.getTimetableId());
        assertEquals("Monday", result.getDay());
    }

    @Test
    void testSaveTimetable() {

        Timetable timetable = new Timetable();
        timetable.setDay("Monday");

        when(repository.save(timetable))
                .thenReturn(timetable);

        Timetable result = service.saveTimetable(timetable);

        assertEquals("Monday", result.getDay());
    }

    @Test
    void testGetAllTimetables() {

        Timetable timetable1 = new Timetable();
        timetable1.setTimetableId(1L);

        Timetable timetable2 = new Timetable();
        timetable2.setTimetableId(2L);

        when(repository.findAll())
                .thenReturn(List.of(timetable1, timetable2));

        List<Timetable> timetables =
                service.getAllTimetables();

        assertEquals(2, timetables.size());
    }

    @Test
    void testDeleteTimetable() {

        service.deleteTimetable(1L);

        verify(repository, times(1))
                .deleteById(1L);
    }
}