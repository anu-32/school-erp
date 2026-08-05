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

import com.erp.school_erp.entity.Timetable;
import com.erp.school_erp.service.TimetableService;

import com.fasterxml.jackson.databind.ObjectMapper;


class TimetableControllerTest {


    private MockMvc mockMvc;


    @Mock
    private TimetableService service;


    @InjectMocks
    private TimetableController controller;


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
    void saveTimetableTest() throws Exception {


        Timetable timetable = new Timetable();

        timetable.setTimetableId(1L);
        timetable.setDay("Monday");
        timetable.setPeriodTime("10:00 AM");
        timetable.setRoomNumber("101");
        timetable.setStatus("Active");


        when(service.saveTimetable(any(Timetable.class)))
                .thenReturn(timetable);



        mockMvc.perform(post("/timetables")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(timetable)))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.day")
                .value("Monday"));



        verify(service)
                .saveTimetable(any(Timetable.class));

    }





    @Test
    void getAllTimetablesTest() throws Exception {


        Timetable timetable = new Timetable();

        timetable.setTimetableId(1L);
        timetable.setDay("Tuesday");


        when(service.getAllTimetables())
                .thenReturn(List.of(timetable));



        mockMvc.perform(get("/timetables"))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()")
                .value(1));



        verify(service)
                .getAllTimetables();

    }





    @Test
    void getTimetableByIdTest() throws Exception {


        Timetable timetable = new Timetable();

        timetable.setTimetableId(1L);
        timetable.setDay("Wednesday");



        when(service.getTimetableById(1L))
                .thenReturn(timetable);



        mockMvc.perform(get("/timetables/1"))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.day")
                .value("Wednesday"));



        verify(service)
                .getTimetableById(1L);

    }





    @Test
    void updateTimetableTest() throws Exception {


        Timetable timetable = new Timetable();

        timetable.setTimetableId(1L);
        timetable.setDay("Thursday");
        timetable.setPeriodTime("11:00 AM");



        when(service.updateTimetable(eq(1L),
                any(Timetable.class)))
                .thenReturn(timetable);



        mockMvc.perform(put("/timetables/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(timetable)))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.day")
                .value("Thursday"));



        verify(service)
                .updateTimetable(eq(1L),
                any(Timetable.class));

    }





    @Test
    void deleteTimetableTest() throws Exception {


        doNothing()
        .when(service)
        .deleteTimetable(1L);



        mockMvc.perform(delete("/timetables/1"))

                .andExpect(status().isOk())
                .andExpect(content()
                .string("Timetable Deleted Successfully"));



        verify(service)
                .deleteTimetable(1L);

    }





    @Test
    void getTimetableByClassIdTest() throws Exception {


        Timetable timetable = new Timetable();

        timetable.setTimetableId(1L);
        timetable.setDay("Friday");



        when(service.getTimetableByClassId(1L))
                .thenReturn(List.of(timetable));



        mockMvc.perform(get("/timetables/class/1"))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()")
                .value(1));



        verify(service)
                .getTimetableByClassId(1L);

    }

}