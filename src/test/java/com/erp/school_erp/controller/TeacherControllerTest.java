package com.erp.school_erp.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.erp.school_erp.dto.TeacherDTO;
import com.erp.school_erp.entity.Teacher;
import com.erp.school_erp.repository.UserRepository;
import com.erp.school_erp.service.TeacherService;
import com.fasterxml.jackson.databind.ObjectMapper;

@WebMvcTest(TeacherController.class)
@AutoConfigureMockMvc(addFilters = false)
class TeacherControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private TeacherService service;

    @MockitoBean
    private UserRepository userRepository;

    private Teacher getTeacher() {

        Teacher teacher = new Teacher();

        teacher.setTeacherId(1L);
        teacher.setTeacherName("Ramesh");
        teacher.setMobile("9876543210");
        teacher.setEmail("ramesh@gmail.com");
        teacher.setQualification("M.Tech");
        teacher.setExperience(8);
        teacher.setStatus("ACTIVE");

        return teacher;
    }

    @Test
    @WithMockUser(roles = "SUPER_ADMIN")
    void testSaveTeacher() throws Exception {

        Teacher teacher = getTeacher();

        when(service.saveTeacher(any(Teacher.class)))
                .thenReturn(teacher);

        mockMvc.perform(post("/teachers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(teacher)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.teacherId").value(1))
                .andExpect(jsonPath("$.teacherName").value("Ramesh"));
    }

    @Test
    @WithMockUser(roles = "SUPER_ADMIN")
    void testGetAllTeachers() throws Exception {

        Teacher teacher = getTeacher();

        when(service.getAllTeachers())
                .thenReturn(List.of(teacher));

        mockMvc.perform(get("/teachers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].teacherId").value(1))
                .andExpect(jsonPath("$[0].teacherName").value("Ramesh"));
    }

    @Test
    @WithMockUser(roles = "SUPER_ADMIN")
    void testGetTeacherById() throws Exception {

        Teacher teacher = getTeacher();

        when(service.getTeacherById(1L))
                .thenReturn(teacher);

        mockMvc.perform(get("/teachers/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.teacherId").value(1))
                .andExpect(jsonPath("$.teacherName").value("Ramesh"));
    }

    @Test
    @WithMockUser(roles = "SUPER_ADMIN")
    void testUpdateTeacher() throws Exception {

        Teacher teacher = getTeacher();
        teacher.setTeacherName("Updated Ramesh");

        when(service.updateTeacher(eq(1L), any(Teacher.class)))
                .thenReturn(teacher);

        mockMvc.perform(put("/teachers/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(teacher)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.teacherName")
                        .value("Updated Ramesh"));
    }

    @Test
    @WithMockUser(roles = "SUPER_ADMIN")
    void testDeleteTeacher() throws Exception {

        doNothing().when(service).deleteTeacher(1L);

        mockMvc.perform(delete("/teachers/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$")
                        .value("Teacher Deleted Successfully"));
    }

    @Test
    @WithMockUser(roles = "SUPER_ADMIN")
    void testGetTeacherByName() throws Exception {

        Teacher teacher = getTeacher();

        when(service.getTeacherByName("Ramesh"))
                .thenReturn(List.of(teacher));

        mockMvc.perform(get("/teachers/name/Ramesh"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].teacherName")
                        .value("Ramesh"));
    }

    @Test
    @WithMockUser(roles = "SUPER_ADMIN")
    void testGetTeacherDTOs() throws Exception {

        TeacherDTO dto = new TeacherDTO();

        dto.setTeacherId(1L);
        dto.setTeacherName("Ramesh");

        when(service.getAllTeacherDTOs())
                .thenReturn(List.of(dto));

        mockMvc.perform(get("/teachers/dto"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].teacherId")
                        .value(1))
                .andExpect(jsonPath("$[0].teacherName")
                        .value("Ramesh"));
    }
}