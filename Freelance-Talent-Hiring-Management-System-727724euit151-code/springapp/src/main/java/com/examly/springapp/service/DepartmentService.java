package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Department;
import com.examly.springapp.repository.DepartmentRepository;

@Service
public class DepartmentService {
    @Autowired
    DepartmentRepository repo;
    public Department addDepartment(Department department){
        return repo.save(department);
    }
    public List<Department> getAllDepartments(){
        return repo.findAll();
    }
    public Department getDepartmentById(Long departmentId){
        return repo.findById(departmentId).orElse(null);
    }
    public Department updateDepartment(Long departmentId, Department department){
        department.setDepartmentId(departmentId);
        return repo.save(department);
    }
    public Page<Department> getDepartmentPage(Pageable pageable){
        return repo.findAll(pageable);
    }
}
