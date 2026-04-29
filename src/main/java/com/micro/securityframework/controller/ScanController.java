package com.micro.securityframework.controller;

import com.micro.securityframework.service.SecurityTestService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
public class ScanController {

    @Autowired
    private SecurityTestService securityTestService;

    @GetMapping("/scan/{id}")
    public String scan(@PathVariable Long id) {
        securityTestService.runDummyScan(id);
        return "redirect:/reports";
    }
}