package com.examly.springapp.repository;

import org.springframework.stereotype.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.examly.springapp.model.InterviewFeedback;


@Repository
public interface InterviewFeedbackRepository extends JpaRepository<InterviewFeedback,Long>{

      List<InterviewFeedback> findByJobApplication_ApplicationId(int applicationId);
}
