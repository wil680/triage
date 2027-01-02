package com.triage.idea;

import java.util.UUID;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Table;
import java.time.Instant;

@Entity
@Table(name = "ideas")
public class Idea {
    @Id
    @GeneratedValue
    private UUID id;
    private UUID tenantId;
    private UUID userId;
    private String title;
    private String description;
    private Instant createdAt;

    protected Idea() {}

    public Idea(UUID tenantId, UUID userId, String title, String description) {
        this.tenantId = tenantId;
        this.userId = userId;
        this.title = title;
        this.description = description;
        this.createdAt = Instant.now();
    }

    public UUID getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public Instant getCreatedAt() { return createdAt; }
}
