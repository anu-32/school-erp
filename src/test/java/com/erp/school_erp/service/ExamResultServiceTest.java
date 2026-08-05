package com.erp.school_erp.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.erp.school_erp.entity.ExamResult;
import com.erp.school_erp.repository.ExamResultRepository;

public class ExamResultServiceTest {

    @Mock
    private ExamResultRepository repository;

    @InjectMocks
    private ExamResultService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetExamResultById() {

        ExamResult result = new ExamResult();
        result.setResultId(1L);
        result.setExamName("Mid Term");

        when(repository.findById(1L))
                .thenReturn(Optional.of(result));

        ExamResult response =
                service.getExamResultById(1L);

        assertEquals(1L, response.getResultId());
        assertEquals("Mid Term",
                response.getExamName());
    }

    @Test
    void testSaveExamResult() {

        ExamResult result = new ExamResult();
        result.setExamName("Final Exam");

        when(repository.save(result))
                .thenReturn(result);

        ExamResult response =
                service.saveExamResult(result);

        assertEquals("Final Exam",
                response.getExamName());
    }

    @Test
    void testGetAllExamResults() {

        ExamResult result1 = new ExamResult();
        result1.setResultId(1L);

        ExamResult result2 = new ExamResult();
        result2.setResultId(2L);

        when(repository.findAll())
                .thenReturn(List.of(result1, result2));

        List<ExamResult> results =
                service.getAllExamResults();

        assertEquals(2, results.size());
    }

    @Test
    void testDeleteExamResult() {

        service.deleteExamResult(1L);

        verify(repository, times(1))
                .deleteById(1L);
    }
}