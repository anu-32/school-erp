package com.erp.school_erp.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.erp.school_erp.dto.SubjectDTO;
import com.erp.school_erp.entity.Subject;
import com.erp.school_erp.service.SubjectService;

import com.fasterxml.jackson.databind.ObjectMapper;


class SubjectControllerTest {


    private MockMvc mockMvc;


    @Mock
    private SubjectService service;


    @InjectMocks
    private SubjectController controller;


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
    void saveSubjectTest() throws Exception {

        Subject subject = new Subject();

        subject.setSubjectId(1L);
        subject.setSubjectName("Computer Science");


        when(service.saveSubject(any(Subject.class)))
                .thenReturn(subject);



        mockMvc.perform(post("/subjects")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(subject)))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.subjectName")
                		.value("Computer Science"));



        verify(service)
                .saveSubject(any(Subject.class));

    }



    @Test
    void getAllSubjectsTest() throws Exception {


        Subject subject = new Subject();

        subject.setSubjectId(1L);
        subject.setSubjectName("Physics");


        when(service.getAllSubjects())
                .thenReturn(List.of(subject));



        mockMvc.perform(get("/subjects"))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()")
                .value(1));


        verify(service)
                .getAllSubjects();

    }




    @Test
    void getSubjectByIdTest() throws Exception {


        Subject subject = new Subject();

        subject.setSubjectId(1L);
        subject.setSubjectName("English");


        when(service.getSubjectById(1L))
                .thenReturn(subject);



        mockMvc.perform(get("/subjects/1"))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.subjectName")
                		.value("English"));


        verify(service)
                .getSubjectById(1L);

    }





    @Test
    void updateSubjectTest() throws Exception {


        Subject subject = new Subject();

        subject.setSubjectId(1L);
        subject.setSubjectName("Advanced Java");



        when(service.updateSubject(eq(1L),
                any(Subject.class)))
                .thenReturn(subject);



        mockMvc.perform(put("/subjects/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(subject)))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.subjectName")
                		.value("Advanced Java"));



        verify(service)
                .updateSubject(eq(1L),
                any(Subject.class));

    }




    @Test
    void deleteSubjectTest() throws Exception {


        doNothing()
        .when(service)
        .deleteSubject(1L);



        mockMvc.perform(delete("/subjects/1"))

                .andExpect(status().isOk())
                .andExpect(content()
                .string("Subject Deleted Successfully"));



        verify(service)
                .deleteSubject(1L);

    }





    @Test
    void getSubjectByNameTest() throws Exception {


        Subject subject = new Subject();

        subject.setSubjectName("Science");


        when(service.getSubjectByName("Science"))
                .thenReturn(Arrays.asList(subject));



        mockMvc.perform(get("/subjects/name/Science"))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].subjectName")
                		.value("Science"));


        verify(service)
                .getSubjectByName("Science");

    }





    @Test
    void getSubjectDTOsTest() throws Exception {


        SubjectDTO dto = new SubjectDTO();


        when(service.getAllSubjectDTOs())
                .thenReturn(List.of(dto));



        mockMvc.perform(get("/subjects/dto"))

                .andExpect(status().isOk());


        verify(service)
                .getAllSubjectDTOs();

    }





    @Test
    void getSubjectsByClassIdTest() throws Exception {


        Subject subject = new Subject();

        subject.setSubjectName("Computer Science");



        when(service.getSubjectsByClassId(1L))
                .thenReturn(List.of(subject));



        mockMvc.perform(get("/subjects/class/1"))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].subjectName")
                		.value("Computer Science"));



        verify(service)
                .getSubjectsByClassId(1L);

    }

}