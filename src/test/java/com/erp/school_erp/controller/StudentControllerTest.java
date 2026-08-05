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
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.erp.school_erp.dto.StudentDTO;
import com.erp.school_erp.entity.Student;
import com.erp.school_erp.service.StudentService;
import com.erp.school_erp.repository.UserRepository;

@WebMvcTest(StudentController.class)
@AutoConfigureMockMvc(addFilters = false)
class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private UserRepository userRepository;
    
    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private StudentService service;

    private Student getStudent() {

        Student student = new Student();

        student.setStudentId(1L);
        student.setStudentName("Rahul");
        student.setGender("Male");
        student.setDateOfBirth("01-01-2010");
        student.setMobile("9876543210");
        student.setEmail("rahul@gmail.com");
        student.setAddress("Hyderabad");
        student.setStatus("ACTIVE");

        return student;
    }

    @Test
    @WithMockUser(roles = "SUPER_ADMIN")
    void testSaveStudent() throws Exception {

        Student student = getStudent();

        when(service.saveStudent(any(Student.class)))
                .thenReturn(student);

        mockMvc.perform(post("/students")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(student)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.studentId").value(1))
                .andExpect(jsonPath("$.studentName").value("Rahul"));
    }

    @Test
    @WithMockUser(roles = "SUPER_ADMIN")
    void testGetAllStudents() throws Exception {

        Student student = getStudent();

        when(service.getAllStudents())
                .thenReturn(List.of(student));

        mockMvc.perform(get("/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].studentId").value(1))
                .andExpect(jsonPath("$[0].studentName").value("Rahul"));
    }

    @Test
    @WithMockUser(roles = "SUPER_ADMIN")
    void testGetStudentById() throws Exception {

        Student student = getStudent();

        when(service.getStudentById(1L))
                .thenReturn(student);

        mockMvc.perform(get("/students/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.studentId").value(1))
                .andExpect(jsonPath("$.studentName").value("Rahul"));
    }
    
    @Test
    @WithMockUser(roles = "SUPER_ADMIN")
    void testUpdateStudent() throws Exception {

        Student student = getStudent();
        student.setStudentName("Updated Rahul");

        when(service.updateStudent(eq(1L), any(Student.class)))
                .thenReturn(student);

        mockMvc.perform(put("/students/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(student)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.studentName")
                        .value("Updated Rahul"));
    }

    @Test
    @WithMockUser(roles = "SUPER_ADMIN")
    void testDeleteStudent() throws Exception {

        doNothing().when(service).deleteStudent(1L);

        mockMvc.perform(delete("/students/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$")
                        .value("Student Deleted Successfully"));
    }

    @Test
    @WithMockUser(roles = "SUPER_ADMIN")
    void testGetStudentsWithPagination() throws Exception {

        Student student = getStudent();

        Page<Student> page =
                new PageImpl<>(
                        List.of(student),
                        PageRequest.of(0, 10),
                        1);

        when(service.getStudents(0, 10))
                .thenReturn(page);

        mockMvc.perform(get("/students/page")
                .param("page", "0")
                .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].studentId")
                        .value(1))
                .andExpect(jsonPath("$.content[0].studentName")
                        .value("Rahul"));
    }

    @Test
    @WithMockUser(roles = "SUPER_ADMIN")
    void testSortStudents() throws Exception {

        Student student = getStudent();

        when(service.getStudentsSorted("studentName"))
                .thenReturn(List.of(student));

        mockMvc.perform(get("/students/sort")
                .param("field", "studentName"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].studentId")
                        .value(1))
                .andExpect(jsonPath("$[0].studentName")
                        .value("Rahul"));
    }

    @Test
    @WithMockUser(roles = "SUPER_ADMIN")
    void testGetStudentByName() throws Exception {

        Student student = getStudent();

        when(service.getStudentByName("Rahul"))
                .thenReturn(List.of(student));

        mockMvc.perform(get("/students/name/Rahul"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].studentName")
                        .value("Rahul"));
    }
    @Test
    @WithMockUser(roles = "SUPER_ADMIN")
    void testSearchStudents() throws Exception {

        Student student = getStudent();

        Page<Student> page =
                new PageImpl<>(
                        List.of(student),
                        PageRequest.of(0, 10),
                        1);

        when(service.searchStudents(eq("Rahul"), any(PageRequest.class)))
                .thenReturn(page);

        mockMvc.perform(get("/students/search")
                .param("studentName", "Rahul")
                .param("page", "0")
                .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].studentId")
                        .value(1))
                .andExpect(jsonPath("$.content[0].studentName")
                        .value("Rahul"));
    }

    @Test
    @WithMockUser(roles = "SUPER_ADMIN")
    void testGetStudentDTOs() throws Exception {

        StudentDTO dto = new StudentDTO();

        dto.setStudentId(1L);
        dto.setStudentName("Rahul");

        when(service.getAllStudentDTOs())
                .thenReturn(List.of(dto));

        mockMvc.perform(get("/students/dto"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].studentId")
                        .value(1))
                .andExpect(jsonPath("$[0].studentName")
                        .value("Rahul"));
    }

    @Test
    @WithMockUser(roles = "SUPER_ADMIN")
    void testGetStudentsByParentId() throws Exception {

        Student student = getStudent();

        when(service.getStudentsByParentId(1L))
                .thenReturn(List.of(student));

        mockMvc.perform(get("/students/parent/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].studentId")
                        .value(1))
                .andExpect(jsonPath("$[0].studentName")
                        .value("Rahul"));
    }

}