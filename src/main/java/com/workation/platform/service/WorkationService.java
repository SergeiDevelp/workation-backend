package com.workation.platform.service;

import com.workation.platform.model.Workation;
import com.workation.platform.repository.WorkationRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WorkationService {
    private final WorkationRepository repository;

    public WorkationService(WorkationRepository repository) {
        this.repository = repository;
    }

    public List<Workation> getAllWorkations() {
        return repository.findAll();
    }
}