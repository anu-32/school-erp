package com.erp.school_erp.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.erp.school_erp.entity.Attendance;
import com.erp.school_erp.service.AttendanceService;

import com.fasterxml.jackson.databind.ObjectMapper;


class AttendanceControllerTest {


    private MockMvc mockMvc;


    @Mock
    private AttendanceService service;


    @InjectMocks
    private AttendanceController controller;


    private ObjectMapper objectMapper;



    @BeforeEach
    void setup() {

        MockitoAnnotations.openMocks(this);

        mockMvc = MockMvcBuilders
                .standaloneSetup(controller)
                .build();

        objectMapper = new ObjectMapper();
    }



    @Test
    void saveAttendanceTest() throws Exception {


        Attendance attendance = new Attendance();

        attendance.setAttendanceId(1L);
        attendance.setStatus("Present");


        when(service.saveAttendance(any(Attendance.class)))
                .thenReturn(attendance);



        mockMvc.perform(post("/attendance")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(attendance)))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status")
                .value("Present"));



        verify(service)
                .saveAttendance(any(Attendance.class));

    }





    @Test
    void getAllAttendanceTest() throws Exception {


        Attendance attendance = new Attendance();

        attendance.setAttendanceId(1L);
        attendance.setStatus("Present");


        when(service.getAllAttendance())
                .thenReturn(List.of(attendance));



        mockMvc.perform(get("/attendance"))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()")
                .value(1));



        verify(service)
                .getAllAttendance();

    }





    @Test
    void getAttendanceByIdTest() throws Exception {


        Attendance attendance = new Attendance();

        attendance.setAttendanceId(1L);
        attendance.setStatus("Absent");



        when(service.getAttendanceById(1L))
                .thenReturn(attendance);



        mockMvc.perform(get("/attendance/1"))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status")
                .value("Absent"));



        verify(service)
                .getAttendanceById(1L);

    }





    @Test
    void updateAttendanceTest() throws Exception {


        Attendance attendance = new Attendance();

        attendance.setAttendanceId(1L);
        attendance.setStatus("Present");



        when(service.updateAttendance(eq(1L),
                any(Attendance.class)))
                .thenReturn(attendance);



        mockMvc.perform(put("/attendance/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(attendance)))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status")
                .value("Present"));



        verify(service)
                .updateAttendance(eq(1L),
                any(Attendance.class));

    }





    @Test
    void deleteAttendanceTest() throws Exception {


        doNothing()
        .when(service)
        .deleteAttendance(1L);



        mockMvc.perform(delete("/attendance/1"))

                .andExpect(status().isOk())
                .andExpect(content()
                .string("Attendance Deleted Successfully"));



        verify(service)
                .deleteAttendance(1L);

    }





    @Test
    void getAttendanceByStudentIdTest() throws Exception {


        Attendance attendance = new Attendance();

        attendance.setAttendanceId(1L);
        attendance.setStatus("Present");



        when(service.getAttendanceByStudentId(10L))
                .thenReturn(List.of(attendance));



        mockMvc.perform(get("/attendance/student/10"))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()")
                .value(1));



        verify(service)
                .getAttendanceByStudentId(10L);

    }

}