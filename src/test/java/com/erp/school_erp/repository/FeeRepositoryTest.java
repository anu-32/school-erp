package com.erp.school_erp.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import com.erp.school_erp.entity.Fee;
import com.erp.school_erp.entity.Student;



@DataJpaTest
public class FeeRepositoryTest {

    @Autowired
    private FeeRepository feeRepository;
    
    @Autowired
    private StudentRepository studentRepository;


    @Test
    void testSaveFee() {

        Fee fee = new Fee();

        fee.setAmount(5000.0);
        fee.setFeeType("Tuition Fee");
        fee.setDueDate("2026-08-10");
        fee.setPaymentStatus("PENDING");

        Fee savedFee = feeRepository.save(fee);

        assertNotNull(savedFee.getFeeId());
        assertEquals("Tuition Fee", savedFee.getFeeType());
    }


    @Test
    void testFindByStudentStudentId() {

        Student student = new Student();

        student.setStudentName("John");
        student.setEmail("john@test.com");
        student.setGender("Male");
        student.setStatus("ACTIVE");

        Student savedStudent = studentRepository.save(student);


        Fee fee = new Fee();

        fee.setAmount(3000.0);
        fee.setFeeType("Transport Fee");
        fee.setDueDate("2026-08-15");
        fee.setPaymentStatus("PAID");
        fee.setStudent(savedStudent);


        feeRepository.save(fee);


        List<Fee> fees =
                feeRepository.findByStudentStudentId(savedStudent.getStudentId());


        assertNotNull(fees);
        assertEquals(1, fees.size());
    }


    @Test
    void testCountByPaymentStatus() {

        Fee fee1 = new Fee();
        fee1.setAmount(5000.0);
        fee1.setFeeType("Tuition Fee");
        fee1.setDueDate("2026-08-10");
        fee1.setPaymentStatus("PAID");

        Fee fee2 = new Fee();
        fee2.setAmount(4000.0);
        fee2.setFeeType("Exam Fee");
        fee2.setDueDate("2026-08-20");
        fee2.setPaymentStatus("PENDING");


        feeRepository.save(fee1);
        feeRepository.save(fee2);


        long count = feeRepository.countByPaymentStatus("PAID");


        assertEquals(1, count);
    }
}