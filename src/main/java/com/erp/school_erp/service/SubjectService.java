package com.erp.school_erp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.erp.school_erp.entity.Subject;
import com.erp.school_erp.repository.SubjectRepository;
import com.erp.school_erp.dto.SubjectDTO;
import java.util.stream.Collectors;

@Service
public class SubjectService {

    private final SubjectRepository repository;

    public SubjectService(SubjectRepository repository) {
        this.repository = repository;
    }

    public Subject saveSubject(Subject subject) {
        return repository.save(subject);
    }

    public List<Subject> getAllSubjects() {
        return repository.findAll();
    }

    public Subject getSubjectById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Subject updateSubject(Long id, Subject subject) {

        Subject existingSubject =
                repository.findById(id).orElse(null);

        if(existingSubject != null) {

            existingSubject.setSubjectName(subject.getSubjectName());
            existingSubject.setSubjectCode(subject.getSubjectCode());
            existingSubject.setDescription(subject.getDescription());
            existingSubject.setStatus(subject.getStatus());

            return repository.save(existingSubject);
        }

        return null;
    }

    public void deleteSubject(Long id) {
        repository.deleteById(id);
    }
    public List<Subject> getSubjectByName(String subjectName) {
        return repository.findBySubjectName(subjectName);
    }
    public List<SubjectDTO> getAllSubjectDTOs() {

        return repository.findAll()
                .stream()
                .map(subject -> {

                    SubjectDTO dto = new SubjectDTO();

                    dto.setSubjectId(subject.getSubjectId());
                    dto.setSubjectName(subject.getSubjectName());

                    return dto;
                })
                .collect(Collectors.toList());
    }
    public List<Subject> getSubjectsByClassId(Long classId) {
        return repository.findByClassRoomClassId(classId);
    }
}