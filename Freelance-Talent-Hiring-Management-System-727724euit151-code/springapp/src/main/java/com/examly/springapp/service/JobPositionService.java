package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.JobPosition;
import com.examly.springapp.repository.JobPositionRepository;

@Service
public class JobPositionService {
    @Autowired
    JobPositionRepository repo;
    public JobPosition addJobPosition(JobPosition jobPosition){
        repo.save(jobPosition);
        return jobPosition;
    }
    public List<JobPosition> getAllJobPositions(){
        return repo.findAll();
    }
    public JobPosition getJobPositionById(Long positionId){
        return repo.findById(positionId).orElse(null);
    }
    public JobPosition updateJobPosition(Long positionId,JobPosition jobPosition){
        jobPosition.setPositionId(positionId);
        return repo.save(jobPosition);
    }
    public List<JobPosition> searchByKeyword(String keyword) {
  
  
    List<JobPosition> positions = repo.findByPositionTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(keyword, keyword);
   return positions;
  } 

}
