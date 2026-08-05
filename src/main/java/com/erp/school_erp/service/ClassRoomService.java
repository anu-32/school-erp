package com.erp.school_erp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.erp.school_erp.entity.ClassRoom;
import com.erp.school_erp.repository.ClassRoomRepository;

@Service
public class ClassRoomService {

    private final ClassRoomRepository repository;

    public ClassRoomService(ClassRoomRepository repository) {
        this.repository = repository;
    }

    public ClassRoom saveClassRoom(ClassRoom classRoom) {
        return repository.save(classRoom);
    }

    public List<ClassRoom> getAllClassRooms() {
        return repository.findAll();
    }

    public ClassRoom getClassRoomById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public ClassRoom updateClassRoom(Long id, ClassRoom classRoom) {

        ClassRoom existingClassRoom =
                repository.findById(id).orElse(null);

        if(existingClassRoom != null) {

            existingClassRoom.setClassName(classRoom.getClassName());
            existingClassRoom.setSection(classRoom.getSection());
            existingClassRoom.setAcademicYear(classRoom.getAcademicYear());
            existingClassRoom.setStatus(classRoom.getStatus());

            return repository.save(existingClassRoom);
        }

        return null;
    }

    public void deleteClassRoom(Long id) {

        ClassRoom classRoom = getClassRoomById(id);

        classRoom.setStatus("INACTIVE");

        repository.save(classRoom);
    }
}