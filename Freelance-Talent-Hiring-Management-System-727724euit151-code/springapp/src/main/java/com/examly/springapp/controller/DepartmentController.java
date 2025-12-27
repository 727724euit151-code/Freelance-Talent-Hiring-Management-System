package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Department;
import com.examly.springapp.service.DepartmentService;
import com.mysql.cj.protocol.x.Ok;

@RestController
@RequestMapping
public class DepartmentController {
    @Autowired
    DepartmentService service;
    @PostMapping("/api/departments")
    public ResponseEntity<Department> addDepartment(@RequestBody Department department){
        try{
        Department d=service.addDepartment(department);
        return ResponseEntity.status(HttpStatus.CREATED).body(d);
        }
        catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }

    }
    @GetMapping("/api/departments")
    public List<Department>getAllDepartments(){
        return service.getAllDepartments();
    }
    @GetMapping("/api/departments/{departmentId}")
    public ResponseEntity<Department> getDepartmentById(@PathVariable Long departmentId){
        Department dpt=service.getDepartmentById(departmentId);
        try{
            return ResponseEntity.status(HttpStatus.OK).body(dpt);
        }
        catch(Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
    @PutMapping("/api/departments/{departmentId}")
    public ResponseEntity<Department> updateDepartment(@PathVariable Long departmentId,@RequestBody Department department){
            
        try {
            Department d=service.updateDepartment(departmentId,department);
            return ResponseEntity.status(HttpStatus.OK).body(d);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
    }
    
    @GetMapping("/api/departments/page/{offset}/{pagesize}")
    public ResponseEntity<Page<Department>> getDepartmentPage(@PathVariable int offset,@PathVariable int pagesize){
        try {
            Pageable pageable =PageRequest.of(offset, pagesize,Sort.by("departmentId"));
            Page<Department> page=service.getDepartmentPage(pageable);
            return ResponseEntity.status(HttpStatus.OK).body(page);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}


    

