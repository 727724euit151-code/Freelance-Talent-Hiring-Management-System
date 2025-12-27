package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.JobPosition;
import com.examly.springapp.service.JobPositionService;

@RestController
@RequestMapping
public class JobPositionController {
    @Autowired
    JobPositionService service;
    @PostMapping("/api/job-positions")
    public ResponseEntity<JobPosition> addJobPosition(@RequestBody JobPosition jobPosition){
        
        JobPosition j=service.addJobPosition(jobPosition);
        return ResponseEntity.status(HttpStatus.CREATED).body(j);
    }
    @GetMapping("/api/job-positions")
    public List<JobPosition> getAllJobPositions(){
    return service.getAllJobPositions();
    }
    @GetMapping("/api/job-positions/{positionId}")
    public ResponseEntity<JobPosition> getJobPositionById(@PathVariable Long positionId){
        JobPosition jo=service.getJobPositionById(positionId);
        return ResponseEntity.status(HttpStatus.OK).body(jo);
    }
    @PutMapping("/api/job-positions/{positionId}")
    public ResponseEntity<JobPosition> updateJobPosition(@PathVariable Long positionId,@RequestBody JobPosition jobPosition){
        JobPosition jo=service.updateJobPosition(positionId, jobPosition);
        return ResponseEntity.status(HttpStatus.OK).body(jo);
    }
    @GetMapping("/api/job-positions/search/{keyword}")
    public ResponseEntity<List<JobPosition>> searchByKeyword(@PathVariable String keyword) {
    try {
  
    List<JobPosition> positions = service.searchByKeyword(keyword);
   
   if (positions.isEmpty()) {
   return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
   }
   return ResponseEntity.status(HttpStatus.OK).body(positions);
  } catch (Exception e) {
   return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
  }
  }


}
