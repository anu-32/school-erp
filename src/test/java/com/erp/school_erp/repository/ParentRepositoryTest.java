package com.erp.school_erp.repository;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.erp.school_erp.entity.Parent;

@DataJpaTest
class ParentRepositoryTest {

    @Autowired
    private ParentRepository parentRepository;

    @Test
    void saveParentTest() {

        Parent parent = new Parent();

        parent.setFatherName("Ramesh");
        parent.setMotherName("Lakshmi");
        parent.setMobile("9876543210");
        parent.setEmail("ramesh@gmail.com");
        parent.setAddress("Hyderabad");

        Parent savedParent = parentRepository.save(parent);

        assertNotNull(savedParent.getParentId());
        assertEquals("Ramesh", savedParent.getFatherName());
        assertEquals("ramesh@gmail.com", savedParent.getEmail());
    }

    @Test
    void findParentByIdTest() {

        Parent parent = new Parent();

        parent.setFatherName("Suresh");
        parent.setMotherName("Anitha");
        parent.setMobile("9876543211");
        parent.setEmail("suresh@gmail.com");
        parent.setAddress("Vijayawada");

        Parent savedParent = parentRepository.save(parent);

        Parent result = parentRepository
                .findById(savedParent.getParentId())
                .orElse(null);

        assertNotNull(result);
        assertEquals("Suresh", result.getFatherName());
    }

    @Test
    void findByEmailTest() {

        Parent parent = new Parent();

        parent.setFatherName("Mahesh");
        parent.setMotherName("Radha");
        parent.setMobile("9876543212");
        parent.setEmail("mahesh@gmail.com");
        parent.setAddress("Guntur");

        parentRepository.save(parent);

        Parent result = parentRepository
                .findByEmail("mahesh@gmail.com");

        assertNotNull(result);
        assertEquals("Mahesh", result.getFatherName());
        assertEquals("mahesh@gmail.com", result.getEmail());
    }
}