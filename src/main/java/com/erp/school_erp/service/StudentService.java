package com.erp.school_erp.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.erp.school_erp.dto.StudentDTO;
import com.erp.school_erp.entity.Student;
import com.erp.school_erp.exception.ResourceNotFoundException;
import com.erp.school_erp.repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repository;
    
    @Autowired
    private StudentRepository studentRepository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    // Save Student
    public Student saveStudent(Student student) {
        return repository.save(student);
    }

    // Get All Students
    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    // Get Student By Id
    public Student getStudentById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Student not found with id : " + id));
    }

    // Update Student
    public Student updateStudent(Long id, Student student) {

        Student existingStudent = repository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Student not found with id : " + id));

        existingStudent.setStudentName(student.getStudentName());
        existingStudent.setGender(student.getGender());
        existingStudent.setDateOfBirth(student.getDateOfBirth());
        existingStudent.setMobile(student.getMobile());
        existingStudent.setEmail(student.getEmail());
        existingStudent.setAddress(student.getAddress());
        existingStudent.setStatus(student.getStatus());

        return repository.save(existingStudent);
    }

    // Delete Student
    public void deleteStudent(Long id) {

        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Student not found with id : " + id);
        }

        repository.deleteById(id);
    }

    // Pagination
    public Page<Student> getStudents(int page, int size) {
        return repository.findAll(PageRequest.of(page, size));
    }

    // Pagination using Pageable
    public Page<Student> getAllStudents(Pageable pageable) {
        return repository.findAll(pageable);
    }

    // Sorting
    public List<Student> getStudentsSorted(String field) {
        return repository.findAll(Sort.by(Sort.Direction.ASC, field));
    }

    // Search by Exact Student Name
    public List<Student> getStudentByName(String studentName) {
        return repository.findByStudentName(studentName);
    }

    // Search with Pagination
    public Page<Student> searchStudents(String studentName,
                                        Pageable pageable) {

        return repository.findByStudentNameContainingIgnoreCase(
                studentName,
                pageable);
    }

    // DTO
    public List<StudentDTO> getAllStudentDTOs() {

        return repository.findAll()
                .stream()
                .map(student -> {

                    StudentDTO dto = new StudentDTO();

                    dto.setStudentId(student.getStudentId());
                    dto.setStudentName(student.getStudentName());

                    return dto;

                })
                .collect(Collectors.toList());
    }

    // Students By Parent
    public List<Student> getStudentsByParentId(Long parentId) {
        return repository.findByParentParentId(parentId);
    }
    
    public void deactivateStudent(Long id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        student.setStatus("INACTIVE");

        studentRepository.save(student);
    }

}