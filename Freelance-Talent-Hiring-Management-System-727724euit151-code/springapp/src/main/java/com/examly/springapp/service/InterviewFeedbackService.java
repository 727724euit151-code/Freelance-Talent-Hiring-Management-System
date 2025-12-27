package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.InterviewFeedback;
import com.examly.springapp.repository.InterviewFeedbackRepository;

@Service
public class InterviewFeedbackService {
     @Autowired
    private InterviewFeedbackRepository repository;

    public InterviewFeedback addFeedback(InterviewFeedback feedback) {
        return repository.save(feedback);
    }

    public List<InterviewFeedback> getAllFeedbacks() {
        return repository.findAll();
    }

    public InterviewFeedback getFeedbackById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public InterviewFeedback updateFeedback(Long id, InterviewFeedback incoming) {
        InterviewFeedback existing = getFeedbackById(id);

        if (existing != null) {
            existing.setContent(incoming.getContent());
            existing.setInternal(incoming.isInternal());
            existing.setInterviewRound(incoming.getInterviewRound());
            // 🔥 DO NOT TOUCH user or jobApplication
            return repository.save(existing);
        }
        return null;
    }

    public List<InterviewFeedback> getByApplication(int appId) {
        return repository.findByJobApplication_ApplicationId(appId);
    }
}