package com.erp.school_erp.repository;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.erp.school_erp.entity.User;


@DataJpaTest
class UserRepositoryTest {


    @Autowired
    private UserRepository userRepository;



    @Test
    void saveUserTest() {

        User user = new User();

        user.setUsername("admin");
        user.setPassword("password");
        user.setStatus("Active");


        User savedUser = userRepository.save(user);


        assertNotNull(savedUser.getUserId());
        assertEquals("admin", savedUser.getUsername());
        assertEquals("Active", savedUser.getStatus());

    }




    @Test
    void findUserByIdTest() {

        User user = new User();

        user.setUsername("teacher");
        user.setPassword("12345");
        user.setStatus("Active");


        User savedUser = userRepository.save(user);


        User result = userRepository
                .findById(savedUser.getUserId())
                .orElse(null);



        assertNotNull(result);
        assertEquals("teacher", result.getUsername());

    }




    @Test
    void findByUsernameTest() {

        User user = new User();

        user.setUsername("admin");
        user.setPassword("admin123");
        user.setStatus("Active");


        userRepository.save(user);



        User result = userRepository
                .findByUsername("admin");



        assertNotNull(result);

        assertEquals("admin",
                result.getUsername());

    }



    @Test
    void findByUsernameWithSpacesTest() {

        User user = new User();

        user.setUsername(" admin ");
        user.setPassword("12345");
        user.setStatus("Active");


        userRepository.save(user);



        User result = userRepository
                .findByUsername("admin");



        assertNotNull(result);

    }

}