package com.erp.school_erp.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.erp.school_erp.entity.Notice;
import com.erp.school_erp.service.NoticeService;

@RestController
@RequestMapping("/notices")
public class NoticeController {

    private final NoticeService service;

    public NoticeController(NoticeService service) {
        this.service = service;
    }

    @PostMapping
    public Notice saveNotice(@RequestBody Notice notice) {
        return service.saveNotice(notice);
    }

    @GetMapping
    public List<Notice> getAllNotices() {
        return service.getAllNotices();
    }

    @GetMapping("/{id}")
    public Notice getNoticeById(@PathVariable Long id) {
        return service.getNoticeById(id);
    }

    @PutMapping("/{id}")
    public Notice updateNotice(@PathVariable Long id,
                               @RequestBody Notice notice) {
        return service.updateNotice(id, notice);
    }

     // ==========================
 // Delete Notice
 // ==========================
 @DeleteMapping("/{id}")
 public ResponseEntity<Void> deleteNotice(@PathVariable Long id) {

     service.deleteNotice(id);

     return ResponseEntity.noContent().build();
 }
}