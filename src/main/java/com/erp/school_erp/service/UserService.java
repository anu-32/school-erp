package com.erp.school_erp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.erp.school_erp.entity.Role;
import com.erp.school_erp.entity.School;
import com.erp.school_erp.entity.User;
import com.erp.school_erp.repository.UserRepository;

import com.erp.school_erp.dto.LoginRequest;
import com.erp.school_erp.dto.LoginResponse;

import com.erp.school_erp.repository.RoleRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import com.erp.school_erp.dto.UserResponse;

@Service
public class UserService {

    private final UserRepository repository;
    
    private final RoleRepository roleRepository;
    
    private final PasswordEncoder passwordEncoder;


    public UserService(UserRepository repository,
            RoleRepository roleRepository,PasswordEncoder passwordEncoder) {

this.repository = repository;
this.roleRepository = roleRepository;
this.passwordEncoder=passwordEncoder;
}
    
    public User saveUser(User user) {

        Role role = roleRepository
                .findById(user.getRole().getId())
                .orElseThrow(() ->
                        new RuntimeException("Role not found"));

        user.setRole(role);

        user.setPassword(
                passwordEncoder.encode(user.getPassword())
        );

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

        if (existingUser != null) {

            Role role = roleRepository
                    .findById(user.getRole().getId())
                    .orElseThrow(() ->
                            new RuntimeException("Role not found"));

            existingUser.setUsername(user.getUsername());

            existingUser.setPassword(
                    passwordEncoder.encode(user.getPassword())
            );

            existingUser.setRole(role);

            existingUser.setSchool(user.getSchool());

            existingUser.setStatus(user.getStatus());

            return repository.save(existingUser);
        }

        return null;
    }


    public void deleteUser(Long id) {
        repository.deleteById(id);
    }



    public User createSchoolAdmin(User user,
            School school,
            Long roleId) {

if (repository.existsByUsername(user.getUsername())) {
throw new RuntimeException("Username already exists");
}

Role role = roleRepository
.findById(roleId)
.orElseThrow(() ->
  new RuntimeException("Role not found"));

user.setSchool(school);
user.setRole(role);
user.setStatus("ACTIVE");

user.setPassword(
passwordEncoder.encode(user.getPassword())
);

return repository.save(user);
}

    public LoginResponse loginAndGenerateToken(LoginRequest request) {


        System.out.println("========== LOGIN ==========");
        System.out.println("Username received = [" + request.getUsername() + "]");
        System.out.println("Password received = [" + request.getPassword() + "]");


        User user = repository.findByUsername(request.getUsername());


        if(user == null) {

            throw new RuntimeException("User Not Found");
        }



        if(!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword())) {

            throw new RuntimeException("Invalid Password");
        }



        System.out.println("Password Matched");



        String token = new com.erp.school_erp.security.JwtUtil()
                .generateToken(user);



        LoginResponse response = new LoginResponse();

        response.setToken(token);
        response.setUsername(user.getUsername());
        response.setRole(user.getRole().getName());
        response.setStatus(user.getStatus());


        return response;
    }
 
    public UserResponse convertToResponse(User user) {

        UserResponse response = new UserResponse();

        response.setUserId(user.getUserId());
        response.setUsername(user.getUsername());
        response.setRole(user.getRole());
        response.setSchool(user.getSchool());
        response.setStatus(user.getStatus());

        return response;
    }
}