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

import com.erp.school_erp.entity.ExamResult;
import com.erp.school_erp.service.ExamResultService;

import com.fasterxml.jackson.databind.ObjectMapper;


class ExamResultControllerTest {


    private MockMvc mockMvc;


    @Mock
    private ExamResultService service;


    @InjectMocks
    private ExamResultController controller;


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
    void saveExamResultTest() throws Exception {


        ExamResult result = new ExamResult();

        result.setResultId(1L);
        result.setExamName("Math Final Exam");
        result.setMarks(95.0);
        result.setGrade("A+");
        result.setStatus("Pass");



        when(service.saveExamResult(any(ExamResult.class)))
                .thenReturn(result);



        mockMvc.perform(post("/exam-results")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(result)))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.examName")
                .value("Math Final Exam"));



        verify(service)
                .saveExamResult(any(ExamResult.class));

    }





    @Test
    void getAllExamResultsTest() throws Exception {


        ExamResult result = new ExamResult();

        result.setResultId(1L);
        result.setExamName("Science Exam");



        when(service.getAllExamResults())
                .thenReturn(List.of(result));



        mockMvc.perform(get("/exam-results"))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()")
                .value(1));



        verify(service)
                .getAllExamResults();

    }





    @Test
    void getExamResultByIdTest() throws Exception {


        ExamResult result = new ExamResult();

        result.setResultId(1L);
        result.setExamName("English Exam");
        result.setMarks(88.0);



        when(service.getExamResultById(1L))
                .thenReturn(result);



        mockMvc.perform(get("/exam-results/1"))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.examName")
                .value("English Exam"));



        verify(service)
                .getExamResultById(1L);

    }





    @Test
    void updateExamResultTest() throws Exception {


        ExamResult result = new ExamResult();

        result.setResultId(1L);
        result.setExamName("Updated Exam");
        result.setMarks(90.0);
        result.setGrade("A");



        when(service.updateExamResult(eq(1L),
                any(ExamResult.class)))
                .thenReturn(result);



        mockMvc.perform(put("/exam-results/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(result)))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.examName")
                .value("Updated Exam"));



        verify(service)
                .updateExamResult(eq(1L),
                any(ExamResult.class));

    }





    @Test
    void deleteExamResultTest() throws Exception {


        doNothing()
        .when(service)
        .deleteExamResult(1L);



        mockMvc.perform(delete("/exam-results/1"))

                .andExpect(status().isOk())
                .andExpect(content()
                .string("Exam Result Deleted Successfully"));



        verify(service)
                .deleteExamResult(1L);

    }

}