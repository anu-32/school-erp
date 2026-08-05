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

import com.erp.school_erp.entity.Syllabus;
import com.erp.school_erp.service.SyllabusService;

import com.fasterxml.jackson.databind.ObjectMapper;


class SyllabusControllerTest {


    private MockMvc mockMvc;


    @Mock
    private SyllabusService service;


    @InjectMocks
    private SyllabusController controller;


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
    void saveSyllabusTest() throws Exception {


        Syllabus syllabus = new Syllabus();

        syllabus.setSyllabusId(1L);
        syllabus.setTitle("Mathematics Syllabus");
        syllabus.setFileName("math.pdf");
        syllabus.setStatus("Active");



        when(service.saveSyllabus(any(Syllabus.class)))
                .thenReturn(syllabus);



        mockMvc.perform(post("/syllabus")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(syllabus)))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title")
                .value("Mathematics Syllabus"));



        verify(service)
                .saveSyllabus(any(Syllabus.class));

    }





    @Test
    void getAllSyllabusTest() throws Exception {


        Syllabus syllabus = new Syllabus();

        syllabus.setSyllabusId(1L);
        syllabus.setTitle("Science Syllabus");



        when(service.getAllSyllabus())
                .thenReturn(List.of(syllabus));



        mockMvc.perform(get("/syllabus"))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()")
                .value(1));



        verify(service)
                .getAllSyllabus();

    }





    @Test
    void getSyllabusByIdTest() throws Exception {


        Syllabus syllabus = new Syllabus();

        syllabus.setSyllabusId(1L);
        syllabus.setTitle("English Syllabus");



        when(service.getSyllabusById(1L))
                .thenReturn(syllabus);



        mockMvc.perform(get("/syllabus/1"))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title")
                .value("English Syllabus"));



        verify(service)
                .getSyllabusById(1L);

    }





    @Test
    void updateSyllabusTest() throws Exception {


        Syllabus syllabus = new Syllabus();

        syllabus.setSyllabusId(1L);
        syllabus.setTitle("Updated Syllabus");
        syllabus.setStatus("Active");



        when(service.updateSyllabus(eq(1L),
                any(Syllabus.class)))
                .thenReturn(syllabus);



        mockMvc.perform(put("/syllabus/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(syllabus)))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title")
                .value("Updated Syllabus"));



        verify(service)
                .updateSyllabus(eq(1L),
                any(Syllabus.class));

    }





    @Test
    void deleteSyllabusTest() throws Exception {


        doNothing()
        .when(service)
        .deleteSyllabus(1L);



        mockMvc.perform(delete("/syllabus/1"))

                .andExpect(status().isOk())
                .andExpect(content()
                .string("Syllabus Deleted Successfully"));



        verify(service)
                .deleteSyllabus(1L);

    }





    @Test
    void getSyllabusByClassIdTest() throws Exception {


        Syllabus syllabus = new Syllabus();

        syllabus.setSyllabusId(1L);
        syllabus.setTitle("Class 10 Syllabus");



        when(service.getSyllabusByClassId(1L))
                .thenReturn(List.of(syllabus));



        mockMvc.perform(get("/syllabus/class/1"))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()")
                .value(1));



        verify(service)
                .getSyllabusByClassId(1L);

    }

}