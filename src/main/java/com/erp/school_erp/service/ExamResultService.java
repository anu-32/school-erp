package com.erp.school_erp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.erp.school_erp.entity.ExamResult;
import com.erp.school_erp.repository.ExamResultRepository;

@Service
public class ExamResultService {

    private final ExamResultRepository repository;

    public ExamResultService(ExamResultRepository repository) {
        this.repository = repository;
    }

    public ExamResult saveExamResult(ExamResult result) {
        return repository.save(result);
    }

    public List<ExamResult> getAllExamResults() {
        return repository.findAll();
    }

    public ExamResult getExamResultById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public ExamResult updateExamResult(Long id, ExamResult result) {

        ExamResult existing = repository.findById(id).orElse(null);

        if(existing != null) {
            existing.setExamName(result.getExamName());
            existing.setMarks(result.getMarks());
            existing.setGrade(result.getGrade());
            existing.setStatus(result.getStatus());
            existing.setStudent(result.getStudent());
            existing.setSubject(result.getSubject());

            return repository.save(existing);
        }

        return null;
    }

    public void deleteExamResult(Long id) {
        repository.deleteById(id);
    }
}