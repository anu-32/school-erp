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

import com.erp.school_erp.entity.Fee;
import com.erp.school_erp.repository.FeeRepository;

public class FeeServiceTest {

    @Mock
    private FeeRepository repository;

    @InjectMocks
    private FeeService service;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetFeeById() {

        Fee fee = new Fee();
        fee.setFeeId(1L);
        fee.setAmount(5000.0);

        when(repository.findById(1L))
                .thenReturn(Optional.of(fee));

        Fee result = service.getFeeById(1L);

        assertEquals(1L, result.getFeeId());
        assertEquals(5000.0, result.getAmount());
    }

    @Test
    void testSaveFee() {

        Fee fee = new Fee();
        fee.setAmount(5000.0);

        when(repository.save(fee))
                .thenReturn(fee);

        Fee result = service.saveFee(fee);

        assertEquals(5000.0, result.getAmount());
    }

    @Test
    void testGetAllFees() {

        Fee fee1 = new Fee();
        fee1.setFeeId(1L);
        fee1.setAmount(5000.0);

        Fee fee2 = new Fee();
        fee2.setFeeId(2L);
        fee2.setAmount(6000.0);

        when(repository.findAll())
                .thenReturn(List.of(fee1, fee2));

        List<Fee> fees = service.getAllFees();

        assertEquals(2, fees.size());
    }

    @Test
    void testDeleteFee() {

        service.deleteFee(1L);

        verify(repository, times(1))
                .deleteById(1L);
    }
}