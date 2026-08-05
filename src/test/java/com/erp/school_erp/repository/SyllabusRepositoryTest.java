package com.erp.school_erp.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.erp.school_erp.entity.ClassRoom;
import com.erp.school_erp.entity.Syllabus;

@DataJpaTest
public class SyllabusRepositoryTest {

    @Autowired
    private SyllabusRepository syllabusRepository;

    @Autowired
    private ClassRoomRepository classRoomRepository;


    @Test
    void testSaveSyllabus() {

        Syllabus syllabus = new Syllabus();

        syllabus.setTitle("Mathematics");
        syllabus.setFileName("maths.pdf");
        syllabus.setStatus("ACTIVE");


        Syllabus savedSyllabus = syllabusRepository.save(syllabus);


        assertNotNull(savedSyllabus.getSyllabusId());
        assertEquals("Mathematics", savedSyllabus.getTitle());
    }


    @Test
    void testFindByClassRoomClassId() {

        ClassRoom classRoom = new ClassRoom();

        // set required fields according to your ClassRoom entity
        classRoom.setClassName("10th");


        ClassRoom savedClassRoom =
                classRoomRepository.save(classRoom);


        Syllabus syllabus = new Syllabus();

        syllabus.setTitle("Science");
        syllabus.setFileName("science.pdf");
        syllabus.setStatus("ACTIVE");
        syllabus.setClassRoom(savedClassRoom);


        syllabusRepository.save(syllabus);


        List<Syllabus> syllabusList =
                syllabusRepository.findByClassRoomClassId(
                        savedClassRoom.getClassId()
                );


        assertNotNull(syllabusList);
        assertEquals(1, syllabusList.size());
    }
}