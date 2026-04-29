package com.micro.securityframework.service;

import com.micro.securityframework.entity.ScanTarget;
import com.micro.securityframework.repository.ScanTargetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TargetService {

    @Autowired
    private ScanTargetRepository scanTargetRepository;

    public ScanTarget saveTarget(ScanTarget target) {
        target.setStatus("ACTIVE");
        return scanTargetRepository.save(target);
    }

    public List<ScanTarget> getAllTargets() {
        return scanTargetRepository.findAll();
    }

    public void deleteById(Long id) {
        scanTargetRepository.deleteById(id);
    }
}