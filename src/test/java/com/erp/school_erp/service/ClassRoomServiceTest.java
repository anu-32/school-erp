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

import com.erp.school_erp.entity.ClassRoom;
import com.erp.school_erp.repository.ClassRoomRepository;

public class ClassRoomServiceTest {

    @Mock
    private ClassRoomRepository repository;

    @InjectMocks
    private ClassRoomService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetClassRoomById() {

        ClassRoom classRoom = new ClassRoom();
        classRoom.setClassId(1L);
        classRoom.setClassName("Class 10");

        when(repository.findById(1L))
                .thenReturn(Optional.of(classRoom));

        ClassRoom result = service.getClassRoomById(1L);

        assertEquals(1L, result.getClassId());
        assertEquals("Class 10", result.getClassName());
    }

    @Test
    void testSaveClassRoom() {

        ClassRoom classRoom = new ClassRoom();
        classRoom.setClassName("Class 10");

        when(repository.save(classRoom))
                .thenReturn(classRoom);

        ClassRoom result = service.saveClassRoom(classRoom);

        assertEquals("Class 10", result.getClassName());
    }

    @Test
    void testGetAllClassRooms() {

        ClassRoom class1 = new ClassRoom();
        class1.setClassId(1L);
        class1.setClassName("Class 10");

        ClassRoom class2 = new ClassRoom();
        class2.setClassId(2L);
        class2.setClassName("Class 9");

        when(repository.findAll())
                .thenReturn(List.of(class1, class2));

        List<ClassRoom> classRooms =
                service.getAllClassRooms();

        assertEquals(2, classRooms.size());
    }

    @Test
    void testDeleteClassRoom() {

        service.deleteClassRoom(1L);

        verify(repository, times(1))
                .deleteById(1L);
    }
}