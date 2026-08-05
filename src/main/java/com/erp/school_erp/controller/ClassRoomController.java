package com.erp.school_erp.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.erp.school_erp.entity.ClassRoom;
import com.erp.school_erp.service.ClassRoomService;

@RestController
@RequestMapping("/classrooms")
public class ClassRoomController {

    private final ClassRoomService service;

    public ClassRoomController(ClassRoomService service) {
        this.service = service;
    }

    @PostMapping
    public ClassRoom saveClassRoom(@RequestBody ClassRoom classRoom) {
        return service.saveClassRoom(classRoom);
    }

    @GetMapping
    public List<ClassRoom> getAllClassRooms() {
        return service.getAllClassRooms();
    }

    @GetMapping("/{id}")
    public ClassRoom getClassRoomById(@PathVariable Long id) {
        return service.getClassRoomById(id);
    }

    @PutMapping("/{id}")
    public ClassRoom updateClassRoom(@PathVariable Long id,
                                     @RequestBody ClassRoom classRoom) {
        return service.updateClassRoom(id, classRoom);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteClassRoom(@PathVariable Long id) {

        service.deleteClassRoom(id);

        return ResponseEntity.ok(
            "ClassRoom Deactivated Successfully"
        );
    }
}