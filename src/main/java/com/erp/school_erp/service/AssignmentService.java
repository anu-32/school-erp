package com.erp.school_erp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.erp.school_erp.entity.Assignment;
import com.erp.school_erp.repository.AssignmentRepository;

@Service
public class AssignmentService {

    private final AssignmentRepository repository;

    public AssignmentService(AssignmentRepository repository) {
        this.repository = repository;
    }

    public Assignment saveAssignment(Assignment assignment) {
        return repository.save(assignment);
    }

    public List<Assignment> getAllAssignments() {
        return repository.findAll();
    }

    public Assignment getAssignmentById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Assignment updateAssignment(Long id, Assignment assignment) {

        Assignment existing = repository.findById(id).orElse(null);

        if (existing != null) {

            existing.setTitle(assignment.getTitle());
            existing.setDescription(assignment.getDescription());
            existing.setDueDate(assignment.getDueDate());
            existing.setStatus(assignment.getStatus());
            existing.setTeacher(assignment.getTeacher());
            existing.setSubject(assignment.getSubject());
            existing.setClassRoom(assignment.getClassRoom());

            return repository.save(existing);
        }

        return null;
    }

    public void deleteAssignment(Long id) {
        repository.deleteById(id);
    }
}