package com.nova.scheduler.model;
import java.time.Instant;
public record Job(Long id, String name, String taskType, String payload, String status, Instant runAt,
 Integer intervalSeconds, Instant nextRunAt, Instant lastRunAt, String lastResult, String workerId,
 Integer attempts, Instant createdAt) {}
