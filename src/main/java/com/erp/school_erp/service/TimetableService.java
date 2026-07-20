package com.erp.school_erp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.erp.school_erp.entity.Timetable;
import com.erp.school_erp.repository.TimetableRepository;

@Service
public class TimetableService {

    private final TimetableRepository repository;

    public TimetableService(TimetableRepository repository) {
        this.repository = repository;
    }

    public Timetable saveTimetable(Timetable timetable) {
        return repository.save(timetable);
    }

    public List<Timetable> getAllTimetables() {
        return repository.findAll();
    }

    public Timetable getTimetableById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Timetable updateTimetable(Long id, Timetable timetable) {

        Timetable existing = repository.findById(id).orElse(null);

        if (existing != null) {
            existing.setDay(timetable.getDay());
            existing.setPeriodTime(timetable.getPeriodTime());
            existing.setRoomNumber(timetable.getRoomNumber());
            existing.setStatus(timetable.getStatus());
            existing.setClassRoom(timetable.getClassRoom());
            existing.setSubject(timetable.getSubject());
            existing.setTeacher(timetable.getTeacher());

            return repository.save(existing);
        }

        return null;
    }

    public void deleteTimetable(Long id) {
        repository.deleteById(id);
    }
    public List<Timetable> getTimetableByClassId(Long classId) {
        return repository.findByClassRoomClassId(classId);
    }
}