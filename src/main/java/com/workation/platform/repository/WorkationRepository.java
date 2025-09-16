package com.workation.platform.repository;

import com.workation.platform.model.Workation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkationRepository extends JpaRepository<Workation, String> {
}