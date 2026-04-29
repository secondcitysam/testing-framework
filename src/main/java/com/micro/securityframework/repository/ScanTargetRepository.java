package com.micro.securityframework.repository;

import com.micro.securityframework.entity.ScanTarget;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ScanTargetRepository extends JpaRepository<ScanTarget, Long> {
}