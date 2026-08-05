package com.erp.school_erp.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.erp.school_erp.entity.School;

@DataJpaTest
class SchoolRepositoryTest {

    @Autowired
    private SchoolRepository schoolRepository;

    @Test
    void saveSchoolTest() {

        School school = new School();

        school.setSchoolName("ABC Public School");
        school.setAddress("Hyderabad");
        school.setStatus("Active");

        School savedSchool = schoolRepository.save(school);

        assertNotNull(savedSchool.getSchoolId());
        assertEquals("ABC Public School", savedSchool.getSchoolName());
    }

    @Test
    void findSchoolByIdTest() {

        School school = new School();

        school.setSchoolName("XYZ School");
        school.setAddress("Vijayawada");
        school.setStatus("Active");

        School savedSchool = schoolRepository.save(school);

        School result = schoolRepository
                .findById(savedSchool.getSchoolId())
                .orElse(null);

        assertNotNull(result);
        assertEquals("XYZ School", result.getSchoolName());
    }

    @Test
    void findAllSchoolsTest() {

        School school1 = new School();
        school1.setSchoolName("School One");
        school1.setAddress("Hyderabad");
        school1.setStatus("Active");

        School school2 = new School();
        school2.setSchoolName("School Two");
        school2.setAddress("Guntur");
        school2.setStatus("Active");

        schoolRepository.save(school1);
        schoolRepository.save(school2);

        List<School> schools = schoolRepository.findAll();

        assertEquals(2, schools.size());
    }

    @Test
    void deleteSchoolTest() {

        School school = new School();

        school.setSchoolName("Delete School");
        school.setAddress("Warangal");
        school.setStatus("Active");

        School savedSchool = schoolRepository.save(school);

        schoolRepository.delete(savedSchool);

        assertFalse(
                schoolRepository.findById(savedSchool.getSchoolId()).isPresent());
    }
}