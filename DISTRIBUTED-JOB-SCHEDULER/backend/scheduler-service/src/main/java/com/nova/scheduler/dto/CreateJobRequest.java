package com.nova.scheduler.dto;
import jakarta.validation.constraints.*;
import java.time.Instant;
public record CreateJobRequest(@NotBlank @Size(max=120) String name,
 @NotBlank @Pattern(regexp="DEMO") String taskType,
 @NotBlank @Size(max=2000) String payload,
 @NotNull Instant runAt,
 @Min(0) @Max(86400) Integer intervalSeconds) {}
