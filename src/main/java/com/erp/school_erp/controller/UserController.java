package com.erp.school_erp.controller;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import org.springframework.http.ResponseEntity;

import com.erp.school_erp.dto.LoginRequest;
import com.erp.school_erp.dto.LoginResponse;
import com.erp.school_erp.entity.School;
import com.erp.school_erp.entity.User;
import com.erp.school_erp.service.SchoolService;
import com.erp.school_erp.service.UserService;
import com.erp.school_erp.dto.UserResponse;

@RestController
@RequestMapping("/users")
public class UserController {


    private final UserService service;

    private final SchoolService schoolService;


    public UserController(UserService service,
                          SchoolService schoolService) {

        this.service = service;
        this.schoolService = schoolService;
    }



    @PostMapping
    public UserResponse saveUser(@RequestBody User user) {

        User savedUser = service.saveUser(user);

        return service.convertToResponse(savedUser);
    }



    @GetMapping
    public List<UserResponse> getAllUsers() {

        return service.getAllUsers()
                .stream()
                .map(service::convertToResponse)
                .toList();
    }



    @GetMapping("/id/{id}")
    public UserResponse getUserById(@PathVariable Long id) {

        User user = service.getUserById(id);

        return service.convertToResponse(user);
    }


    @PutMapping("/id/{id}")
    public UserResponse updateUser(@PathVariable Long id,
                                   @RequestBody User user) {

        User updatedUser = service.updateUser(id, user);

        return service.convertToResponse(updatedUser);
    }



    @DeleteMapping("/id/{id}")
    public String deleteUser(@PathVariable Long id) {

        service.deleteUser(id);

        return "User Deleted Successfully";
    }



    // ==============================
    // Create School Administrator
    // ==============================

 // ==============================
 // Create School Administrator
 // ==============================

 @PreAuthorize("hasRole('SUPER_ADMIN')")
 @PostMapping("/create-school-admin")
 public User createSchoolAdmin(
         @RequestBody User user,
         @RequestParam Long schoolId,
         @RequestParam Long roleId) {


     School school = schoolService
             .getSchoolById(schoolId);


     return service.createSchoolAdmin(
    	        user,
    	        school,
    	        roleId
    	);
 }
    




    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @RequestBody LoginRequest request) {


        LoginResponse response =
                service.loginAndGenerateToken(request);


        return ResponseEntity.ok(response);
    }

}