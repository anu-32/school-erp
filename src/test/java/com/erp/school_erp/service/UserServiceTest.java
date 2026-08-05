package com.erp.school_erp.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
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

import com.erp.school_erp.dto.LoginRequest;
import com.erp.school_erp.dto.LoginResponse;
import com.erp.school_erp.entity.Role;
import com.erp.school_erp.entity.User;
import com.erp.school_erp.repository.UserRepository;

public class UserServiceTest {

    @Mock
    private UserRepository repository;

    @InjectMocks
    private UserService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetUserById() {

        User user = new User();
        user.setUserId(1L);
        user.setUsername("superadmin");

        when(repository.findById(1L))
                .thenReturn(Optional.of(user));

        User result = service.getUserById(1L);

        assertEquals(1L, result.getUserId());
        assertEquals("superadmin", result.getUsername());
    }

    @Test
    void testSaveUser() {

        User user = new User();
        user.setUsername("admin");

        when(repository.save(user))
                .thenReturn(user);

        User result = service.saveUser(user);

        assertEquals("admin", result.getUsername());
    }

    @Test
    void testGetAllUsers() {

        User user1 = new User();
        user1.setUserId(1L);

        User user2 = new User();
        user2.setUserId(2L);

        when(repository.findAll())
                .thenReturn(List.of(user1, user2));

        List<User> users = service.getAllUsers();

        assertEquals(2, users.size());
    }

    @Test
    void testDeleteUser() {

        service.deleteUser(1L);

        verify(repository, times(1))
                .deleteById(1L);
    }

    @Test
    void testLoginSuccess() {

        LoginRequest request = new LoginRequest();
        request.setUsername("superadmin");
        request.setPassword("admin123");

        Role role = new Role();
        role.setName("SUPER_ADMIN");

        User user = new User();
        user.setUsername("superadmin");
        user.setPassword("admin123");
        user.setStatus("ACTIVE");
        user.setRole(role);

        when(repository.findByUsername("superadmin"))
                .thenReturn(user);

        LoginResponse result = service.loginAndGenerateToken(request);

        assertEquals("superadmin", result.getUsername());
        assertEquals("SUPER_ADMIN", result.getRole());
        assertEquals("ACTIVE", result.getStatus());
        assertNotNull(result.getToken());
    }

    @Test
    void testLoginInvalidPassword() {

        LoginRequest request = new LoginRequest();
        request.setUsername("superadmin");
        request.setPassword("wrong");

        Role role = new Role();
        role.setName("SUPER_ADMIN");

        User user = new User();
        user.setUsername("superadmin");
        user.setPassword("admin123");
        user.setStatus("ACTIVE");
        user.setRole(role);

        when(repository.findByUsername("superadmin"))
                .thenReturn(user);

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> service.loginAndGenerateToken(request));

        assertEquals("Invalid Password", exception.getMessage());
    }

    @Test
    void testLoginUserNotFound() {

        LoginRequest request = new LoginRequest();
        request.setUsername("unknown");
        request.setPassword("admin123");

        when(repository.findByUsername("unknown"))
                .thenReturn(null);

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> service.loginAndGenerateToken(request));

        assertEquals("User Not Found", exception.getMessage());
    }
}