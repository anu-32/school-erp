package com.erp.school_erp.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.times;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.erp.school_erp.entity.Notice;
import com.erp.school_erp.repository.NoticeRepository;

public class NoticeServiceTest {

    @Mock
    private NoticeRepository repository;

    @InjectMocks
    private NoticeService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetNoticeById() {

        Notice notice = new Notice();
        notice.setNoticeId(1L);
        notice.setTitle("Holiday Notice");

        when(repository.findById(1L))
                .thenReturn(Optional.of(notice));

        Notice result = service.getNoticeById(1L);

        assertEquals(1L, result.getNoticeId());
        assertEquals("Holiday Notice", result.getTitle());
    }

    @Test
    void testSaveNotice() {

        Notice notice = new Notice();
        notice.setTitle("Exam Notice");

        when(repository.save(notice))
                .thenReturn(notice);

        Notice result = service.saveNotice(notice);

        assertEquals("Exam Notice", result.getTitle());
    }

    @Test
    void testGetAllNotices() {

        Notice notice1 = new Notice();
        notice1.setNoticeId(1L);

        Notice notice2 = new Notice();
        notice2.setNoticeId(2L);

        when(repository.findAll())
                .thenReturn(List.of(notice1, notice2));

        List<Notice> notices = service.getAllNotices();

        assertEquals(2, notices.size());
    }

    @Test
    void testDeleteNotice() {

        service.deleteNotice(1L);

        verify(repository, times(1))
                .deleteById(1L);
    }
}