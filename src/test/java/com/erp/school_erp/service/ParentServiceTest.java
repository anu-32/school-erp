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

import com.erp.school_erp.entity.Parent;
import com.erp.school_erp.repository.ParentRepository;

public class ParentServiceTest {

    @Mock
    private ParentRepository repository;

    @InjectMocks
    private ParentService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetParentById() {

        Parent parent = new Parent();
        parent.setParentId(1L);
        parent.setFatherName("Ramesh");

        when(repository.findById(1L))
                .thenReturn(Optional.of(parent));

        Parent result = service.getParentById(1L);

        assertEquals(1L, result.getParentId());
        assertEquals("Ramesh", result.getFatherName());
    }

    @Test
    void testSaveParent() {

        Parent parent = new Parent();
        parent.setFatherName("Ramesh");

        when(repository.save(parent))
                .thenReturn(parent);

        Parent result = service.saveParent(parent);

        assertEquals("Ramesh", result.getFatherName());
    }

    @Test
    void testGetAllParents() {

        Parent parent1 = new Parent();
        parent1.setParentId(1L);
        parent1.setFatherName("Ramesh");

        Parent parent2 = new Parent();
        parent2.setParentId(2L);
        parent2.setFatherName("Suresh");

        when(repository.findAll())
                .thenReturn(List.of(parent1, parent2));

        List<Parent> parents = service.getAllParents();

        assertEquals(2, parents.size());
    }

    @Test
    void testDeleteParent() {

        service.deleteParent(1L);

        verify(repository, times(1))
                .deleteById(1L);
    }
}