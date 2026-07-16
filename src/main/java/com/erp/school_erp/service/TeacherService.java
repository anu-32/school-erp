package com.erp.school_erp.service;

import java.util.List;
import com.erp.school_erp.exception.ResourceNotFoundException;


import org.springframework.stereotype.Service;

import com.erp.school_erp.entity.Teacher;
import com.erp.school_erp.repository.TeacherRepository;
import com.erp.school_erp.dto.TeacherDTO;
import java.util.stream.Collectors;

@Service
public class TeacherService {

    private final TeacherRepository repository;

    public TeacherService(TeacherRepository repository) {
        this.repository = repository;
    }

    public Teacher saveTeacher(Teacher teacher) {
        return repository.save(teacher);
    }

    public List<Teacher> getAllTeachers() {
        return repository.findAll();
    }

    public Teacher getTeacherById(Long id) {
    	return repository.findById(id)
                .orElseThrow(() ->
                    new ResourceNotFoundException(
                        "Teacher not found with id: " + id));
    }

    public Teacher updateTeacher(Long id, Teacher teacher) {

        Teacher existingTeacher =
                repository.findById(id).orElse(null);

        if(existingTeacher != null) {

            existingTeacher.setTeacherName(teacher.getTeacherName());
            existingTeacher.setMobile(teacher.getMobile());
            existingTeacher.setEmail(teacher.getEmail());
            existingTeacher.setQualification(teacher.getQualification());
            existingTeacher.setExperience(teacher.getExperience());
            existingTeacher.setStatus(teacher.getStatus());

            return repository.save(existingTeacher);
        }

        return null;
    }

    public void deleteTeacher(Long id) {
        repository.deleteById(id);
    }
    public List<Teacher> getTeacherByName(String teacherName) {
        return repository.findByTeacherName(teacherName);
    }
    public List<TeacherDTO> getAllTeacherDTOs() {

        return repository.findAll()
                .stream()
                .map(teacher -> {

                    TeacherDTO dto = new TeacherDTO();

                    dto.setTeacherId(teacher.getTeacherId());
                    dto.setTeacherName(teacher.getTeacherName());

                    return dto;
                })
                .collect(Collectors.toList());
    }
}