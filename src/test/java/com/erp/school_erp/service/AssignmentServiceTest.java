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

import com.erp.school_erp.entity.Assignment;
import com.erp.school_erp.repository.AssignmentRepository;

public class AssignmentServiceTest {

    @Mock
    private AssignmentRepository repository;

    @InjectMocks
    private AssignmentService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAssignmentById() {

        Assignment assignment = new Assignment();
        assignment.setAssignmentId(1L);
        assignment.setTitle("Java Assignment");

        when(repository.findById(1L))
                .thenReturn(Optional.of(assignment));

        Assignment result =
                service.getAssignmentById(1L);

        assertEquals(1L, result.getAssignmentId());
        assertEquals("Java Assignment",
                result.getTitle());
    }

    @Test
    void testSaveAssignment() {

        Assignment assignment = new Assignment();
        assignment.setTitle("Spring Boot Assignment");

        when(repository.save(assignment))
                .thenReturn(assignment);

        Assignment result =
                service.saveAssignment(assignment);

        assertEquals("Spring Boot Assignment",
                result.getTitle());
    }

    @Test
    void testGetAllAssignments() {

        Assignment assignment1 = new Assignment();
        assignment1.setAssignmentId(1L);

        Assignment assignment2 = new Assignment();
        assignment2.setAssignmentId(2L);

        when(repository.findAll())
                .thenReturn(List.of(assignment1, assignment2));

        List<Assignment> assignments =
                service.getAllAssignments();

        assertEquals(2, assignments.size());
    }

    @Test
    void testDeleteAssignment() {

        service.deleteAssignment(1L);

        verify(repository, times(1))
                .deleteById(1L);
    }
}