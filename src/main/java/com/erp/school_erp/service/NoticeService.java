package com.erp.school_erp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.erp.school_erp.entity.Notice;
import com.erp.school_erp.repository.NoticeRepository;

@Service
public class NoticeService {

    private final NoticeRepository repository;

    public NoticeService(NoticeRepository repository) {
        this.repository = repository;
    }

    public Notice saveNotice(Notice notice) {
        return repository.save(notice);
    }

    public List<Notice> getAllNotices() {
        return repository.findAll();
    }

    public Notice getNoticeById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Notice updateNotice(Long id, Notice notice) {

        Notice existing = repository.findById(id).orElse(null);

        if (existing != null) {
            existing.setTitle(notice.getTitle());
            existing.setMessage(notice.getMessage());
            existing.setPublishDate(notice.getPublishDate());
            existing.setStatus(notice.getStatus());

            return repository.save(existing);
        }

        return null;
    }

    public void deleteNotice(Long id) {
        repository.deleteById(id);
    }
}