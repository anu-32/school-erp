package com.erp.school_erp.service;

import java.util.List;

import com.erp.school_erp.exception.ResourceNotFoundException;

import org.springframework.stereotype.Service;

import com.erp.school_erp.entity.Student;
import com.erp.school_erp.repository.StudentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import java.util.stream.Collectors;

import com.erp.school_erp.dto.StudentDTO;


@Service
public class StudentService {
    @Autowired
    private  StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public Student saveStudent(Student student) {
        return repository.save(student);
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public Student getStudentById(Long id) {
    	return repository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Student not found with id: " + id));
    }

    public Student updateStudent(Long id, Student student) {

        Student existingStudent =
                repository.findById(id).orElse(null);

        if(existingStudent != null) {

            existingStudent.setStudentName(student.getStudentName());
            existingStudent.setGender(student.getGender());
            existingStudent.setDateOfBirth(student.getDateOfBirth());
            existingStudent.setMobile(student.getMobile());
            existingStudent.setEmail(student.getEmail());
            existingStudent.setAddress(student.getAddress());
            existingStudent.setStatus(student.getStatus());

            return repository.save(existingStudent);
        }

        return null;
    }

    public void deleteStudent(Long id) {
        repository.deleteById(id);
    }
    
    public Page<Student> getStudents(int page, int size) {
        return repository.findAll(PageRequest.of(page, size));
    }
    public List<Student> getStudentsSorted(String field) {
        return repository.findAll(Sort.by(field));
    }
    public List<Student> getStudentByName(String studentName) {
        return repository.findByStudentName(studentName);
    }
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
    public List<Student> getStudentsByParentId(Long parentId) {
        return repository.findByParentParentId(parentId);
    }
}