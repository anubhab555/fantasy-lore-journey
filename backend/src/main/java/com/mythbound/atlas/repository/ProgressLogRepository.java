package com.mythbound.atlas.repository;

import com.mythbound.atlas.domain.ProgressLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProgressLogRepository extends JpaRepository<ProgressLog, Long> {
}

