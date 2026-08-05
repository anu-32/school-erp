package com.erp.school_erp.service;

	import static org.junit.jupiter.api.Assertions.assertEquals;
	import static org.mockito.Mockito.when;
	import static org.mockito.Mockito.verify;
	import static org.mockito.Mockito.times;

	import java.util.List;
	import java.util.Optional;

	import org.junit.jupiter.api.BeforeEach;
	import org.junit.jupiter.api.Test;
	import org.mockito.InjectMocks;
	import org.mockito.Mock;
	import org.mockito.MockitoAnnotations;

	import com.erp.school_erp.entity.Teacher;
	import com.erp.school_erp.repository.TeacherRepository;

	public class TecherServiceTest {

	    @Mock
	    private TeacherRepository repository;

	    @InjectMocks
	    private TeacherService service;

	    @BeforeEach
	    void setUp() {
	        MockitoAnnotations.openMocks(this);
	    }

	    @Test
	    void testGetTeacherById() {

	        Teacher teacher = new Teacher();
	        teacher.setTeacherId(1L);
	        teacher.setTeacherName("Ramesh");

	        when(repository.findById(1L))
	                .thenReturn(Optional.of(teacher));

	        Teacher result = service.getTeacherById(1L);

	        assertEquals(1L, result.getTeacherId());
	        assertEquals("Ramesh", result.getTeacherName());
	    }

	    @Test
	    void testSaveTeacher() {

	        Teacher teacher = new Teacher();
	        teacher.setTeacherName("Ramesh");

	        when(repository.save(teacher))
	                .thenReturn(teacher);

	        Teacher result = service.saveTeacher(teacher);

	        assertEquals("Ramesh", result.getTeacherName());
	    }

	    @Test
	    void testGetAllTeachers() {

	        Teacher teacher1 = new Teacher();
	        teacher1.setTeacherId(1L);
	        teacher1.setTeacherName("Ramesh");

	        Teacher teacher2 = new Teacher();
	        teacher2.setTeacherId(2L);
	        teacher2.setTeacherName("Suresh");

	        when(repository.findAll())
	                .thenReturn(List.of(teacher1, teacher2));

	        List<Teacher> teachers = service.getAllTeachers();

	        assertEquals(2, teachers.size());
	    }

	    @Test
	    void testDeleteTeacher() {

	        service.deleteTeacher(1L);

	        verify(repository, times(1))
	                .deleteById(1L);
	    }
	}

