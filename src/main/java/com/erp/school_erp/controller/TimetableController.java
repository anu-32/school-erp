package com.erp.school_erp.controller;

import java.util.List;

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
    public List<Timetable> getAllTimetables() {
        return service.getAllTimetables();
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
    public String deleteTimetable(@PathVariable Long id) {
        service.deleteTimetable(id);
        return "Timetable Deleted Successfully";
    }
    @GetMapping("/class/{classId}")
    public List<Timetable> getTimetableByClassId(
            @PathVariable Long classId) {

        return service.getTimetableByClassId(classId);
    }
}
