package com.erp.school_erp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.erp.school_erp.entity.Fee;
import com.erp.school_erp.repository.FeeRepository;

@Service
public class FeeService {

    private final FeeRepository repository;

    public FeeService(FeeRepository repository) {
        this.repository = repository;
    }

    public Fee saveFee(Fee fee) {
        return repository.save(fee);
    }

    public List<Fee> getAllFees() {
        return repository.findAll();
    }

    public Fee getFeeById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Fee updateFee(Long id, Fee fee) {

        Fee existingFee = repository.findById(id).orElse(null);

        if (existingFee != null) {

            existingFee.setAmount(fee.getAmount());
            existingFee.setFeeType(fee.getFeeType());
            existingFee.setDueDate(fee.getDueDate());
            existingFee.setPaymentStatus(fee.getPaymentStatus());
            existingFee.setStudent(fee.getStudent());

            return repository.save(existingFee);
        }

        return null;
    }

    public void deleteFee(Long id) {
    	if (!repository.existsById(id)) {
            throw new RuntimeException("Fee not found");
        }
    	
        repository.deleteById(id);
    }
    public List<Fee> getFeesByStudentId(Long studentId) {
        return repository.findByStudentStudentId(studentId);
    }
    
}