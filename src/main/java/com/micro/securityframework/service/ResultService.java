package com.micro.securityframework.service;

import com.micro.securityframework.entity.TestResult;
import com.micro.securityframework.repository.TestResultRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ResultService {

    @Autowired
    private TestResultRepository testResultRepository;

    public TestResult saveResult(TestResult result) {
        result.setCreatedAt(LocalDateTime.now());
        return testResultRepository.save(result);
    }

    public List<TestResult> getAllResults() {
        return testResultRepository.findAll();
    }
}