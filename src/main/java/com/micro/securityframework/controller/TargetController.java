package com.micro.securityframework.controller;

import com.micro.securityframework.entity.ScanTarget;
import com.micro.securityframework.service.TargetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class TargetController {

    @Autowired
    private TargetService targetService;

    @GetMapping("/targets")
    public String targets(Model model) {
        model.addAttribute("targets", targetService.getAllTargets());
        return "targets";
    }

    @PostMapping("/targets/save")
    public String save(ScanTarget target) {
        targetService.saveTarget(target);
        return "redirect:/targets";
    }

    @GetMapping("/targets/delete/{id}")
    public String delete(@PathVariable Long id) {
        targetService.deleteById(id);
        return "redirect:/targets";
    }
}