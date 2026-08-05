package com.erp.school_erp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.erp.school_erp.entity.Parent;
import com.erp.school_erp.repository.ParentRepository;


@Service
public class ParentService {


    private final ParentRepository repository;


    public ParentService(ParentRepository repository) {
        this.repository = repository;
    }


    // Create Parent
    public Parent saveParent(Parent parent) {
        return repository.save(parent);
    }


    // Get All Parents
    public List<Parent> getAllParents() {
        return repository.findAll();
    }


    // Get Parent By Id
    public Parent getParentById(Long id) {

        return repository.findById(id)
                .orElseThrow(() -> 
                new RuntimeException("Parent not found"));
    }


    // Update Parent
    public Parent updateParent(Long id, Parent parent) {

        Parent existingParent = getParentById(id);

        existingParent.setFatherName(parent.getFatherName());
        existingParent.setMotherName(parent.getMotherName());
        existingParent.setMobile(parent.getMobile());
        existingParent.setEmail(parent.getEmail());
        existingParent.setAddress(parent.getAddress());

        return repository.save(existingParent);
    }


    // Delete Parent
   // public void deleteParent(Long id) {

     //   repository.deleteById(id);
    //}
    
    public void deleteParent(Long id) {

        Parent parent = getParentById(id);

        if (!parent.getStudents().isEmpty()) {
            throw new RuntimeException(
                    "Cannot delete parent because students are assigned.");
        }

        repository.delete(parent);
    }
}