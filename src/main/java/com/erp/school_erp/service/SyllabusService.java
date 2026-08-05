package com.erp.school_erp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.erp.school_erp.entity.Syllabus;
import com.erp.school_erp.repository.SyllabusRepository;

@Service
public class SyllabusService {

    private final SyllabusRepository repository;

    public SyllabusService(SyllabusRepository repository) {
        this.repository = repository;
    }

    public Syllabus saveSyllabus(Syllabus syllabus) {
        return repository.save(syllabus);
    }

    public List<Syllabus> getAllSyllabus() {
        return repository.findAll();
    }

    public Syllabus getSyllabusById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Syllabus updateSyllabus(Long id, Syllabus syllabus) {

        Syllabus existing = repository.findById(id).orElse(null);

        if (existing != null) {
            existing.setTitle(syllabus.getTitle());
            existing.setFileName(syllabus.getFileName());
            existing.setStatus(syllabus.getStatus());
            existing.setClassRoom(syllabus.getClassRoom());

            return repository.save(existing);
        }

        return null;
    }

    public void deleteSyllabus(Long id) {

        Syllabus syllabus = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Syllabus not found"));

        repository.delete(syllabus);
    }

    public List<Syllabus> getSyllabusByClassId(Long classId) {
        return repository.findByClassRoomClassId(classId);
    }
}