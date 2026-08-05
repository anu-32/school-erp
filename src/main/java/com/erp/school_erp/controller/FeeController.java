package com.erp.school_erp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.erp.school_erp.entity.Fee;
import com.erp.school_erp.service.FeeService;

@RestController
@RequestMapping("/fees")
public class FeeController {

    private final FeeService service;

    public FeeController(FeeService service) {
        this.service = service;
    }

    @PostMapping
    public Fee saveFee(@RequestBody Fee fee) {
        return service.saveFee(fee);
    }

    @GetMapping
    public List<Fee> getAllFees() {
        return service.getAllFees();
    }

    @GetMapping("/{id}")
    public Fee getFeeById(@PathVariable Long id) {
        return service.getFeeById(id);
    }

    @PutMapping("/{id}")
    public Fee updateFee(@PathVariable Long id,
                         @RequestBody Fee fee) {
        return service.updateFee(id, fee);
    }
        
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteFee(@PathVariable Long id) {

        service.deleteFee(id);

        return new ResponseEntity<>("Fee Deleted Successfully", HttpStatus.OK);
    }
    
    @GetMapping("/student/{studentId}")
    public List<Fee> getFeesByStudentId(
            @PathVariable Long studentId) {

        return service.getFeesByStudentId(studentId);
    }
}