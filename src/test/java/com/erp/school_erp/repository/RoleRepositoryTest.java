package com.erp.school_erp.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.erp.school_erp.entity.Role;

@DataJpaTest
public class RoleRepositoryTest {

    @Autowired
    private RoleRepository roleRepository;


    @Test
    void testSaveRole() {

        Role role = new Role();

        role.setId(100L);
        role.setName("TEST_ADMIN");


        Role savedRole = roleRepository.save(role);


        assertNotNull(savedRole);
        assertEquals("TEST_ADMIN", savedRole.getName());
    }


    @Test
    void testFindByName() {

        Role role = new Role();

        role.setId(101L);
        role.setName("TEACHER");


        roleRepository.save(role);


        Role foundRole =
                roleRepository.findByName("TEACHER");


        assertNotNull(foundRole);
        assertEquals("TEACHER", foundRole.getName());
    }
}