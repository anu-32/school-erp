package com.erp.school_erp.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.erp.school_erp.entity.Notice;

@DataJpaTest
public class NoticeRepositoryTest {

    @Autowired
    private NoticeRepository noticeRepository;


    @Test
    void testSaveNotice() {

        Notice notice = new Notice();

        notice.setTitle("Holiday Notice");
        notice.setMessage("School will be closed on Monday");
        notice.setPublishDate("2026-08-01");
        notice.setStatus("ACTIVE");


        Notice savedNotice = noticeRepository.save(notice);


        assertNotNull(savedNotice.getNoticeId());
        assertEquals("Holiday Notice", savedNotice.getTitle());
    }


    @Test
    void testFindById() {

        Notice notice = new Notice();

        notice.setTitle("Exam Notice");
        notice.setMessage("Final exams start next week");
        notice.setPublishDate("2026-08-10");
        notice.setStatus("ACTIVE");


        Notice savedNotice = noticeRepository.save(notice);


        Optional<Notice> result =
                noticeRepository.findById(savedNotice.getNoticeId());


        assertNotNull(result);
        assertEquals("Exam Notice", result.get().getTitle());
    }


    @Test
    void testDeleteNotice() {

        Notice notice = new Notice();

        notice.setTitle("Old Notice");
        notice.setMessage("Remove this notice");
        notice.setPublishDate("2026-07-01");
        notice.setStatus("INACTIVE");


        Notice savedNotice = noticeRepository.save(notice);


        noticeRepository.deleteById(savedNotice.getNoticeId());


        Optional<Notice> result =
                noticeRepository.findById(savedNotice.getNoticeId());


        assertEquals(false, result.isPresent());
    }
}