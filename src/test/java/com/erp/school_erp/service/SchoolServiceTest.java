package com.erp.school_erp.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.erp.school_erp.entity.School;
import com.erp.school_erp.repository.SchoolRepository;


public class SchoolServiceTest {


    @Mock
    private SchoolRepository repository;


    @InjectMocks
    private SchoolService service;



    @BeforeEach
    void setup() {

        MockitoAnnotations.openMocks(this);

    }




    @Test
    void saveSchoolTest() {


        School school = new School();

        school.setSchoolName("ABC School");
        school.setAddress("Hyderabad");


        when(repository.existsBySchoolName("ABC School"))
                .thenReturn(false);


        when(repository.save(school))
                .thenReturn(school);



        School saved =
                service.saveSchool(school);



        assertNotNull(saved);

        assertEquals(
                "ABC School",
                saved.getSchoolName()
        );


        verify(repository)
                .save(school);

    }





    @Test
    void duplicateSchoolTest() {


        School school = new School();

        school.setSchoolName("ABC School");



        when(repository.existsBySchoolName("ABC School"))
                .thenReturn(true);



        RuntimeException exception =
                assertThrows(
                    RuntimeException.class,
                    () -> service.saveSchool(school)
                );


        assertEquals(
            "School already exists",
            exception.getMessage()
        );

    }





    @Test
    void getAllSchoolsTest() {


        School school1 = new School();

        school1.setSchoolName("ABC School");


        School school2 = new School();

        school2.setSchoolName("XYZ School");



        when(repository.findAll())
                .thenReturn(
                    Arrays.asList(school1, school2)
                );



        List<School> schools =
                service.getAllSchools();



        assertEquals(
                2,
                schools.size()
        );

    }





    @Test
    void getSchoolByIdTest() {


        School school = new School();

        school.setSchoolId(1L);
        school.setSchoolName("ABC School");



        when(repository.findById(1L))
                .thenReturn(
                    Optional.of(school)
                );



        School result =
                service.getSchoolById(1L);



        assertNotNull(result);

        assertEquals(
                "ABC School",
                result.getSchoolName()
        );

    }





    @Test
    void updateSchoolTest() {


        School existing = new School();

        existing.setSchoolId(1L);
        existing.setSchoolName("Old School");


        School updated = new School();

        updated.setSchoolName("New School");
        updated.setAddress("Hyderabad");



        when(repository.findById(1L))
                .thenReturn(
                    Optional.of(existing)
                );


        when(repository.save(existing))
                .thenReturn(existing);



        School result =
                service.updateSchool(
                        1L,
                        updated
                );



        assertEquals(
                "New School",
                result.getSchoolName()
        );

    }





    @Test
    void activateSchoolTest() {


        School school = new School();

        school.setStatus("INACTIVE");



        when(repository.findById(1L))
                .thenReturn(
                    Optional.of(school)
                );


        when(repository.save(school))
                .thenReturn(school);



        School result =
                service.activateSchool(1L);



        assertEquals(
                "ACTIVE",
                result.getStatus()
        );

    }





    @Test
    void deactivateSchoolTest() {


        School school = new School();

        school.setStatus("ACTIVE");



        when(repository.findById(1L))
                .thenReturn(
                    Optional.of(school)
                );


        when(repository.save(school))
                .thenReturn(school);



        School result =
                service.deactivateSchool(1L);



        assertEquals(
                "INACTIVE",
                result.getStatus()
        );

    }

}