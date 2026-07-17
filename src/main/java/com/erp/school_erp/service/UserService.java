package com.erp.school_erp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.erp.school_erp.entity.User;
import com.erp.school_erp.repository.UserRepository;

import com.erp.school_erp.dto.LoginRequest;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public User saveUser(User user) {
        return repository.save(user);
    }

    public List<User> getAllUsers() {
        return repository.findAll();
    }
    public User getUserById(Long id) {
        return repository.findById(id).orElse(null);
    }
    public User updateUser(Long id, User user) {

        User existingUser = repository.findById(id).orElse(null);

        if(existingUser != null) {

            existingUser.setUsername(user.getUsername());
            existingUser.setPassword(user.getPassword());
            existingUser.setRole(user.getRole());
            existingUser.setStatus(user.getStatus());

            return repository.save(existingUser);
        }

        return null;
    }
    public void deleteUser(Long id) {
        repository.deleteById(id);
    }
    
    public String login(LoginRequest request) {

        User user = repository.findByUsername(request.getUsername());

        if(user == null) {
            return "User Not Found";
        }

        if(user.getPassword().equals(request.getPassword())) {
            return "Login Successful";
        }

        return "Invalid Password";
    }
    public String loginAndGenerateToken(LoginRequest request) {

        User user = repository.findByUsername(request.getUsername());

        if (user == null) {
            return "User Not Found";
        }

        if (user.getPassword().equals(request.getPassword())) {
            return com.erp.school_erp.security.JwtUtil
                    .generateToken(user.getUsername());
        }

        return "Invalid Password";
    }
}