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

import com.erp.school_erp.entity.ClassRoom;
import com.erp.school_erp.service.ClassRoomService;

import com.fasterxml.jackson.databind.ObjectMapper;


class ClassRoomControllerTest {


    private MockMvc mockMvc;


    @Mock
    private ClassRoomService service;


    @InjectMocks
    private ClassRoomController controller;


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
    void saveClassRoomTest() throws Exception {


        ClassRoom classRoom = new ClassRoom();

        classRoom.setClassId(1L);
        classRoom.setClassName("10th");


        when(service.saveClassRoom(any(ClassRoom.class)))
                .thenReturn(classRoom);



        mockMvc.perform(post("/classrooms")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(classRoom)))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.className")
                .value("10th"));



        verify(service)
                .saveClassRoom(any(ClassRoom.class));

    }




    @Test
    void getAllClassRoomsTest() throws Exception {


        ClassRoom classRoom = new ClassRoom();

        classRoom.setClassId(1L);
        classRoom.setClassName("10th");


        when(service.getAllClassRooms())
                .thenReturn(List.of(classRoom));



        mockMvc.perform(get("/classrooms"))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()")
                .value(1));



        verify(service)
                .getAllClassRooms();

    }




    @Test
    void getClassRoomByIdTest() throws Exception {


        ClassRoom classRoom = new ClassRoom();

        classRoom.setClassId(1L);
        classRoom.setClassName("9th");



        when(service.getClassRoomById(1L))
                .thenReturn(classRoom);



        mockMvc.perform(get("/classrooms/1"))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.className")
                .value("9th"));



        verify(service)
                .getClassRoomById(1L);

    }





    @Test
    void updateClassRoomTest() throws Exception {


        ClassRoom classRoom = new ClassRoom();

        classRoom.setClassId(1L);
        classRoom.setClassName("Updated Class");



        when(service.updateClassRoom(eq(1L),
                any(ClassRoom.class)))
                .thenReturn(classRoom);



        mockMvc.perform(put("/classrooms/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(classRoom)))

                .andExpect(status().isOk())
                .andExpect(jsonPath("$.className")
                .value("Updated Class"));



        verify(service)
                .updateClassRoom(eq(1L),
                any(ClassRoom.class));

    }





    @Test
    void deleteClassRoomTest() throws Exception {


        doNothing()
        .when(service)
        .deleteClassRoom(1L);



        mockMvc.perform(delete("/classrooms/1"))

                .andExpect(status().isOk())
                .andExpect(content()
                .string("ClassRoom Deleted Successfully"));



        verify(service)
                .deleteClassRoom(1L);

    }

}