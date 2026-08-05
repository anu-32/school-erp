package com.erp.school_erp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.erp.school_erp.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {


    // Login
    @Query("select u from User u where trim(u.username)=trim(:username)")
    User findByUsername(@Param("username") String username);



    // Check duplicate username
    boolean existsByUsername(String username);



    // Get users by school
    List<User> findBySchoolSchoolId(Long schoolId);

}