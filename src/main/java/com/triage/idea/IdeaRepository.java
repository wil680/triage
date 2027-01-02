package com.triage.idea;

import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IdeaRepository extends JpaRepository<Idea, UUID>{
    List<Idea> findByTenantId(UUID tenantId);
}
