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

import com.erp.school_erp.entity.Attendance;
import com.erp.school_erp.repository.AttendanceRepository;

public class AttendanceServiceTest {

    @Mock
    private AttendanceRepository repository;

    @InjectMocks
    private AttendanceService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAttendanceById() {

        Attendance attendance = new Attendance();
        attendance.setAttendanceId(1L);
        attendance.setStatus("PRESENT");

        when(repository.findById(1L))
                .thenReturn(Optional.of(attendance));

        Attendance result = service.getAttendanceById(1L);

        assertEquals(1L, result.getAttendanceId());
        assertEquals("PRESENT", result.getStatus());
    }

    @Test
    void testSaveAttendance() {

        Attendance attendance = new Attendance();
        attendance.setStatus("PRESENT");

        when(repository.save(attendance))
                .thenReturn(attendance);

        Attendance result = service.saveAttendance(attendance);

        assertEquals("PRESENT", result.getStatus());
    }

    @Test
    void testGetAllAttendance() {

        Attendance attendance1 = new Attendance();
        attendance1.setAttendanceId(1L);

        Attendance attendance2 = new Attendance();
        attendance2.setAttendanceId(2L);

        when(repository.findAll())
                .thenReturn(List.of(attendance1, attendance2));

        List<Attendance> attendanceList =
                service.getAllAttendance();

        assertEquals(2, attendanceList.size());
    }

    @Test
    void testDeleteAttendance() {

        service.deleteAttendance(1L);

        verify(repository, times(1))
                .deleteById(1L);
    }
}