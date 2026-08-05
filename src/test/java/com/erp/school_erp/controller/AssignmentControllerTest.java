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

import com.erp.school_erp.entity.Assignment;
import com.erp.school_erp.service.AssignmentService;

import com.fasterxml.jackson.databind.ObjectMapper;


class AssignmentControllerTest {


    private MockMvc mockMvc;


    @Mock
    private AssignmentService service;


    @InjectMocks
    private AssignmentController controller;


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
    void saveAssignmentTest() throws Exception {


        Assignment assignment = new Assignment();

        assignment.setAssignmentId(1L);
        assignment.setTitle("Math Homework");
        assignment.setDescription("Complete exercises 1 to 10");
        assignment.setDueDate("2026-07-30");
        assignment.setStatus("Active");



        when(service.saveAssignment(any(Assignment.class)))
                .thenReturn(assignment);



        mockMvc.perform(post("/assignments")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(assignment)))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title")
                .value("Math Homework"));



        verify(service)
                .saveAssignment(any(Assignment.class));

    }





    @Test
    void getAllAssignmentsTest() throws Exception {


        Assignment assignment = new Assignment();

        assignment.setAssignmentId(1L);
        assignment.setTitle("Science Project");



        when(service.getAllAssignments())
                .thenReturn(List.of(assignment));



        mockMvc.perform(get("/assignments"))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()")
                .value(1));



        verify(service)
                .getAllAssignments();

    }





    @Test
    void getAssignmentByIdTest() throws Exception {


        Assignment assignment = new Assignment();

        assignment.setAssignmentId(1L);
        assignment.setTitle("English Assignment");



        when(service.getAssignmentById(1L))
                .thenReturn(assignment);



        mockMvc.perform(get("/assignments/1"))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title")
                .value("English Assignment"));



        verify(service)
                .getAssignmentById(1L);

    }





    @Test
    void updateAssignmentTest() throws Exception {


        Assignment assignment = new Assignment();

        assignment.setAssignmentId(1L);
        assignment.setTitle("Updated Assignment");
        assignment.setStatus("Completed");



        when(service.updateAssignment(eq(1L),
                any(Assignment.class)))
                .thenReturn(assignment);



        mockMvc.perform(put("/assignments/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(assignment)))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title")
                .value("Updated Assignment"));



        verify(service)
                .updateAssignment(eq(1L),
                any(Assignment.class));

    }





    @Test
    void deleteAssignmentTest() throws Exception {


        doNothing()
        .when(service)
        .deleteAssignment(1L);



        mockMvc.perform(delete("/assignments/1"))

                .andExpect(status().isOk())
                .andExpect(content()
                .string("Assignment Deleted Successfully"));



        verify(service)
                .deleteAssignment(1L);

    }

}