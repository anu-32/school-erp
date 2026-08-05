package com.erp.school_erp.repository;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.erp.school_erp.entity.ClassRoom;

@DataJpaTest
class ClassRoomRepositoryTest {

    @Autowired
    private ClassRoomRepository classRoomRepository;

    @Test
    void saveClassRoomTest() {

        ClassRoom classRoom = new ClassRoom();

        classRoom.setClassName("Grade 6");
        classRoom.setSection("A");
        classRoom.setStatus("Active");

        ClassRoom savedClassRoom = classRoomRepository.save(classRoom);

        assertNotNull(savedClassRoom.getClassId());
        assertEquals("Grade 6", savedClassRoom.getClassName());
    }

    @Test
    void findClassRoomByIdTest() {

        ClassRoom classRoom = new ClassRoom();

        classRoom.setClassName("Grade 7");
        classRoom.setSection("B");
        classRoom.setStatus("Active");

        ClassRoom savedClassRoom = classRoomRepository.save(classRoom);

        ClassRoom result = classRoomRepository
                .findById(savedClassRoom.getClassId())
                .orElse(null);

        assertNotNull(result);
        assertEquals("Grade 7", result.getClassName());
    }

    @Test
    void findAllClassRoomsTest() {

        ClassRoom classRoom1 = new ClassRoom();
        classRoom1.setClassName("Grade 8");
        classRoom1.setSection("A");
        classRoom1.setStatus("Active");

        ClassRoom classRoom2 = new ClassRoom();
        classRoom2.setClassName("Grade 9");
        classRoom2.setSection("B");
        classRoom2.setStatus("Active");

        classRoomRepository.save(classRoom1);
        classRoomRepository.save(classRoom2);

        List<ClassRoom> classRooms = classRoomRepository.findAll();

        assertEquals(2, classRooms.size());
    }

    @Test
    void deleteClassRoomTest() {

        ClassRoom classRoom = new ClassRoom();

        classRoom.setClassName("Grade 10");
        classRoom.setSection("C");
        classRoom.setStatus("Active");

        ClassRoom savedClassRoom = classRoomRepository.save(classRoom);

        classRoomRepository.delete(savedClassRoom);

        assertFalse(
                classRoomRepository.findById(savedClassRoom.getClassId()).isPresent());
    }
}