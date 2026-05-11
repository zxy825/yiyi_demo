package com.yiyi.ootd.repository;

import com.yiyi.ootd.domain.entity.OotdAiGenerationLog;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Handles persistence for AI generation logs.
 */
public interface OotdAiGenerationLogRepository extends JpaRepository<OotdAiGenerationLog, Long> {
}

