package com.wxh.aiplatformbackend.service;

import com.wxh.aiplatformbackend.entity.Submission;
import com.wxh.aiplatformbackend.mapper.SubmissionMapper;
import org.springframework.stereotype.Service;

@Service
public class SubmissionService {

    private final SubmissionMapper submissionMapper;

    public SubmissionService(SubmissionMapper submissionMapper) {
        this.submissionMapper = submissionMapper;
    }

    public void submitCode(Submission submission) {
        submissionMapper.insert(submission);
    }
}
