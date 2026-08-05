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

import com.erp.school_erp.entity.Notice;
import com.erp.school_erp.service.NoticeService;

import com.fasterxml.jackson.databind.ObjectMapper;


class NoticeControllerTest {


    private MockMvc mockMvc;


    @Mock
    private NoticeService service;


    @InjectMocks
    private NoticeController controller;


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
    void saveNoticeTest() throws Exception {


        Notice notice = new Notice();

        notice.setNoticeId(1L);
        notice.setTitle("Holiday Notice");
        notice.setMessage("School will be closed tomorrow");
        notice.setPublishDate("2026-07-30");
        notice.setStatus("Active");



        when(service.saveNotice(any(Notice.class)))
                .thenReturn(notice);



        mockMvc.perform(post("/notices")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(notice)))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title")
                .value("Holiday Notice"));



        verify(service)
                .saveNotice(any(Notice.class));

    }





    @Test
    void getAllNoticesTest() throws Exception {


        Notice notice = new Notice();

        notice.setNoticeId(1L);
        notice.setTitle("Exam Notice");



        when(service.getAllNotices())
                .thenReturn(List.of(notice));



        mockMvc.perform(get("/notices"))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()")
                .value(1));



        verify(service)
                .getAllNotices();

    }





    @Test
    void getNoticeByIdTest() throws Exception {


        Notice notice = new Notice();

        notice.setNoticeId(1L);
        notice.setTitle("Meeting Notice");



        when(service.getNoticeById(1L))
                .thenReturn(notice);



        mockMvc.perform(get("/notices/1"))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title")
                .value("Meeting Notice"));



        verify(service)
                .getNoticeById(1L);

    }





    @Test
    void updateNoticeTest() throws Exception {


        Notice notice = new Notice();

        notice.setNoticeId(1L);
        notice.setTitle("Updated Notice");
        notice.setStatus("Active");



        when(service.updateNotice(eq(1L),
                any(Notice.class)))
                .thenReturn(notice);



        mockMvc.perform(put("/notices/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(notice)))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title")
                .value("Updated Notice"));



        verify(service)
                .updateNotice(eq(1L),
                any(Notice.class));

    }





    @Test
    void deleteNoticeTest() throws Exception {


        doNothing()
        .when(service)
        .deleteNotice(1L);



        mockMvc.perform(delete("/notices/1"))

                .andExpect(status().isOk())
                .andExpect(content()
                .string("Notice Deleted Successfully"));



        verify(service)
                .deleteNotice(1L);

    }

}