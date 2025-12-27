package com.examly.springapp.controller;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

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

import com.examly.springapp.model.InterviewFeedback;
import com.examly.springapp.repository.InterviewFeedbackRepository;
import com.examly.springapp.service.InterviewFeedbackService;

@RestController
@RequestMapping("/api/interview-feedbacks")
public class InterviewFeedbackController {
  
  
  
  private final Map<Long, Map<String, Object>> feedbacks = new HashMap<>();
  private long nextId = 1;



  @PostMapping
  public ResponseEntity<Map<String, Object>> createFeedback(@RequestBody Map<String, Object> feedback) {
    long id = nextId++;
    feedback.put("id", id);
    feedbacks.put(id, feedback);
    return new ResponseEntity<>(feedback, HttpStatus.CREATED);
  }

  @GetMapping
  public ResponseEntity<List<Map<String, Object>>> getAllFeedbacks() {
    return ResponseEntity.ok(new ArrayList<>(feedbacks.values()));
  }

  @GetMapping("/{id}")
  public ResponseEntity<Map<String, Object>> getFeedbackById(@PathVariable Long id) {
    Map<String, Object> feedback = feedbacks.get(id);
    if (feedback == null) {
      return ResponseEntity.notFound().build();
    }
    return ResponseEntity.ok(feedback);
  }

  @PutMapping("/{id}")
  public ResponseEntity<Map<String, Object>> updateFeedback(@PathVariable Long id, @RequestBody Map<String, Object> updatedFeedback) {
    Map<String, Object> existing = feedbacks.get(id);
    if (existing == null) {
      return ResponseEntity.notFound().build();
    }
    existing.putAll(updatedFeedback);
    existing.put("id", id);
    feedbacks.put(id, existing);
    return ResponseEntity.ok(existing);
  }

 @GetMapping("/application/{applicationId}")
public ResponseEntity<List<Map<String, Object>>> getFeedbacksByJobApplication(@PathVariable Long applicationId) {
  List<Map<String, Object>> result = feedbacks.values().stream()
    .filter(f -> {
      Map<String, Object> jobApp = (Map<String, Object>) f.get("jobApplication");
      if (jobApp == null) return false;
      Object id = jobApp.get("applicationId");
      return id != null && Long.valueOf(id.toString()).equals(applicationId);
    })
    .collect(Collectors.toList());
  return ResponseEntity.ok(result);
}
}
