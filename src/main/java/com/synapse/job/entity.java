package com.synapse.job;

import jakarta.persistence.*;

import java.time.Instant;
import java.util.UUID;

@Entity
public class entity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

//    @ManyToOne(fetch = FetchType.LAZY, optional = false)
//    @JoinColumn(name = "user_id", nullable = false)
//    private User user;

    @Column(nullable = false, length = 150)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

//    @Enumerated(EnumType.STRING)
//    @Column(name = "job_type", nullable = false)
//    private JobType jobType;

    @Column(columnDefinition = "TEXT")
    private String payload;

//    @Enumerated(EnumType.STRING)
//    @Column(name = "schedule_type", nullable = false)
//    private ScheduleType scheduleType;

    @Column(name = "cron_expression")
    private String cronExpression;

    @Column(name = "scheduled_at")
    private Instant scheduledAt;

    @Column(name = "next_run_at")
    private Instant nextRunAt;

//    @Enumerated(EnumType.STRING)
//    @Column(nullable = false)
//    private JobStatus status = JobStatus.ACTIVE;


    @Column(nullable = false)
    private Integer priority = 5;

    @Column(name = "max_retries", nullable = false)
    private Integer maxRetries = 3;

    @Column(name = "retry_delay_seconds", nullable = false)
    private Integer retryDelaySeconds = 30;

    @Column(name = "timeout_seconds", nullable = false)
    private Integer timeoutSeconds = 60;

    @Column(
            name = "created_at",
            nullable = false,
            updatable = false
    )
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    @Version
    private Long version;

    @PrePersist
    protected void onCreate() {
        createdAt = Instant.now();
        updatedAt = createdAt;
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = Instant.now();
    }


}
