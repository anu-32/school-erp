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

import com.erp.school_erp.entity.Parent;
import com.erp.school_erp.service.ParentService;

import com.fasterxml.jackson.databind.ObjectMapper;


class ParentControllerTest {


    private MockMvc mockMvc;


    @Mock
    private ParentService service;


    @InjectMocks
    private ParentController controller;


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
    void saveParentTest() throws Exception {


        Parent parent = new Parent();

        parent.setParentId(1L);
        parent.setFatherName("Ramesh Kumar");
        parent.setMotherName("Lakshmi");
        parent.setMobile("9876543210");
        parent.setEmail("parent@gmail.com");



        when(service.saveParent(any(Parent.class)))
                .thenReturn(parent);



        mockMvc.perform(post("/parents")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(parent)))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.fatherName")
                .value("Ramesh Kumar"));



        verify(service)
                .saveParent(any(Parent.class));

    }





    @Test
    void getAllParentsTest() throws Exception {


        Parent parent = new Parent();

        parent.setParentId(1L);
        parent.setFatherName("Suresh");


        when(service.getAllParents())
                .thenReturn(List.of(parent));



        mockMvc.perform(get("/parents"))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()")
                .value(1));



        verify(service)
                .getAllParents();

    }





    @Test
    void getParentByIdTest() throws Exception {


        Parent parent = new Parent();

        parent.setParentId(1L);
        parent.setFatherName("Ravi Kumar");



        when(service.getParentById(1L))
                .thenReturn(parent);



        mockMvc.perform(get("/parents/1"))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.fatherName")
                .value("Ravi Kumar"));



        verify(service)
                .getParentById(1L);

    }





    @Test
    void updateParentTest() throws Exception {


        Parent parent = new Parent();

        parent.setParentId(1L);
        parent.setFatherName("Updated Father");



        when(service.updateParent(eq(1L),
                any(Parent.class)))
                .thenReturn(parent);



        mockMvc.perform(put("/parents/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(parent)))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.fatherName")
                .value("Updated Father"));



        verify(service)
                .updateParent(eq(1L),
                any(Parent.class));

    }





    @Test
    void deleteParentTest() throws Exception {


        doNothing()
        .when(service)
        .deleteParent(1L);



        mockMvc.perform(delete("/parents/1"))

                .andExpect(status().isOk())
                .andExpect(content()
                .string("Parent Deleted Successfully"));



        verify(service)
                .deleteParent(1L);

    }

}