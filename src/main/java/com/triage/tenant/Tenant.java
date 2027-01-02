package com.triage.tenant;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "tenants")
public class Tenant {
    @Id
    @GeneratedValue
    private UUID id;
    private String name;
    private Instant createdAt;

    protected Tenant() {}

    public UUID getId() { return id; }
    public String getName() { return name; }
}
