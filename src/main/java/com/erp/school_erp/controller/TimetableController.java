package com.erp.school_erp.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.erp.school_erp.entity.Timetable;
import com.erp.school_erp.service.TimetableService;

@RestController
@RequestMapping("/timetables")
public class TimetableController {

    private final TimetableService service;

    public TimetableController(TimetableService service) {
        this.service = service;
    }

    @PostMapping
    public Timetable saveTimetable(@RequestBody Timetable timetable) {
        return service.saveTimetable(timetable);
    }

    @GetMapping
    /*public List<Timetable> getAllTimetables() {
        return service.getAllTimetables();
    }*/
    public List<Timetable> getAllTimetables() {

        List<Timetable> list = service.getAllTimetables();

        for (Timetable t : list) {

            System.out.println("--------------------------------");
            System.out.println("Timetable ID : " + t.getTimetableId());

            if (t.getSubject() != null) {
                System.out.println("Subject ID   : " + t.getSubject().getSubjectId());
                System.out.println("Subject Name : " + t.getSubject().getSubjectName());
            } else {
                System.out.println("Subject is NULL");
            }
        }

        return list;
    }

    @GetMapping("/{id}")
    public Timetable getTimetableById(@PathVariable Long id) {
        return service.getTimetableById(id);
    }

    @PutMapping("/{id}")
    public Timetable updateTimetable(@PathVariable Long id,
                                     @RequestBody Timetable timetable) {
        return service.updateTimetable(id, timetable);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteTimetable(@PathVariable Long id) {

        service.deleteTimetable(id);

        return ResponseEntity.ok(
            Map.of("message", "Timetable Deleted Successfully")
        );
    }
    @GetMapping("/class/{classId}")
    public List<Timetable> getTimetableByClassId(
            @PathVariable Long classId) {

        return service.getTimetableByClassId(classId);
    }
}
