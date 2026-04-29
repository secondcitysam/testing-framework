package com.micro.securityframework.controller;

import com.micro.securityframework.service.ResultService;
import com.micro.securityframework.service.TargetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @Autowired
    private TargetService targetService;

    @Autowired
    private ResultService resultService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        model.addAttribute("targetCount",
                targetService.getAllTargets().size());

        model.addAttribute("reportCount",
                resultService.getAllResults().size());

        return "dashboard";
    }
}