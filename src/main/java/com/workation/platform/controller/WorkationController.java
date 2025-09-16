package com.workation.platform.controller;

import com.workation.platform.model.Workation;
import com.workation.platform.service.WorkationService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/workflex")
@CrossOrigin(origins = "http://localhost:4200")
public class WorkationController {
    private final WorkationService service;

    public WorkationController(WorkationService service) {
        this.service = service;
    }

    @GetMapping("/workation")
    public List<Workation> getWorkations() {
        return service.getAllWorkations();
    }
}