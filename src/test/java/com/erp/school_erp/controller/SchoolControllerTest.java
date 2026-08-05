package com.erp.school_erp.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

import org.springframework.boot.test.mock.mockito.MockBean;

import org.springframework.http.MediaType;

import org.springframework.test.web.servlet.MockMvc;

import com.erp.school_erp.entity.School;
import com.erp.school_erp.service.SchoolService;

import com.fasterxml.jackson.databind.ObjectMapper;


@WebMvcTest(SchoolController.class)
public class SchoolControllerTest {


    @Autowired
    private MockMvc mockMvc;


    @MockBean
    private SchoolService service;


    @Autowired
    private ObjectMapper objectMapper;



    @Test
    void createSchoolTest() throws Exception {


        School school = new School();

        school.setSchoolId(1L);
        school.setSchoolName("ABC International School");
        school.setAddress("Hyderabad");
        school.setEmail("abc@gmail.com");
        school.setPhoneNumber("9876543210");
        school.setStatus("ACTIVE");


        when(service.saveSchool(any(School.class)))
                .thenReturn(school);



        mockMvc.perform(post("/schools")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(school)))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.schoolName")
                        .value("ABC International School"));
    }





    @Test
    void getAllSchoolsTest() throws Exception {


        School school = new School();

        school.setSchoolId(1L);
        school.setSchoolName("ABC School");
        school.setStatus("ACTIVE");


        List<School> schools =
                Arrays.asList(school);



        when(service.getAllSchools())
                .thenReturn(schools);



        mockMvc.perform(get("/schools"))

                .andExpect(status().isOk())

                .andExpect(jsonPath("$.length()")
                        .value(1))

                .andExpect(jsonPath("$[0].schoolName")
                        .value("ABC School"));

    }





    @Test
    void getSchoolByIdTest() throws Exception {


        School school = new School();

        school.setSchoolId(1L);
        school.setSchoolName("ABC School");


        when(service.getSchoolById(1L))
                .thenReturn(school);



        mockMvc.perform(get("/schools/1"))

                .andExpect(status().isOk())

                .andExpect(jsonPath("$.schoolName")
                        .value("ABC School"));

    }





    @Test
    void updateSchoolTest() throws Exception {


        School school = new School();

        school.setSchoolId(1L);
        school.setSchoolName("ABC Updated School");



        when(service.updateSchool(
                any(Long.class),
                any(School.class)))
                .thenReturn(school);



        mockMvc.perform(put("/schools/1")

                .contentType(MediaType.APPLICATION_JSON)

                .content(objectMapper.writeValueAsString(school)))

                .andExpect(status().isOk())

                .andExpect(jsonPath("$.schoolName")
                        .value("ABC Updated School"));

    }





    @Test
    void activateSchoolTest() throws Exception {


        School school = new School();

        school.setSchoolId(1L);
        school.setStatus("ACTIVE");


        when(service.activateSchool(1L))
                .thenReturn(school);



        mockMvc.perform(put("/schools/activate/1"))

                .andExpect(status().isOk())

                .andExpect(jsonPath("$.status")
                        .value("ACTIVE"));

    }





    @Test
    void deactivateSchoolTest() throws Exception {


        School school = new School();

        school.setSchoolId(1L);
        school.setStatus("INACTIVE");


        when(service.deactivateSchool(1L))
                .thenReturn(school);



        mockMvc.perform(put("/schools/deactivate/1"))

                .andExpect(status().isOk())

                .andExpect(jsonPath("$.status")
                        .value("INACTIVE"));

    }

}