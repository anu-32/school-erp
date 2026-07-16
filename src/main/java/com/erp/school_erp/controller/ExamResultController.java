package com.erp.school_erp.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.erp.school_erp.entity.ExamResult;
import com.erp.school_erp.service.ExamResultService;

@RestController
@RequestMapping("/exam-results")
public class ExamResultController {

    private final ExamResultService service;

    public ExamResultController(ExamResultService service) {
        this.service = service;
    }

    @PostMapping
    public ExamResult saveExamResult(@RequestBody ExamResult result) {
        return service.saveExamResult(result);
    }

    @GetMapping
    public List<ExamResult> getAllExamResults() {
        return service.getAllExamResults();
    }

    @GetMapping("/{id}")
    public ExamResult getExamResultById(@PathVariable Long id) {
        return service.getExamResultById(id);
    }

    @PutMapping("/{id}")
    public ExamResult updateExamResult(@PathVariable Long id,
                                       @RequestBody ExamResult result) {
        return service.updateExamResult(id, result);
    }

    @DeleteMapping("/{id}")
    public String deleteExamResult(@PathVariable Long id) {
        service.deleteExamResult(id);
        return "Exam Result Deleted Successfully";
    }
}