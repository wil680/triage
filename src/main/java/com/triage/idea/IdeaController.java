package com.triage.idea;

import jakarta.validation.Valid;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ideas")
public class IdeaController {
    // todo: remove when jwt is introduced 
    private static final UUID TENANT_ID = UUID.fromString("00000000-0000-0000-0000-000000000001");
    private static final UUID USER_ID = UUID.fromString("00000000-0000-0000-0000-000000000002");

    private final IdeaRepository ideas;

    public IdeaController(IdeaRepository ideas) {
        this.ideas = ideas;
    }

    @GetMapping
    public List<Idea> list() {
        return ideas.findByTenantId(TENANT_ID);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Idea create(@Valid @RequestBody CreateIdeaRequest request) {
        Idea idea = new Idea(TENANT_ID, USER_ID, request.title(), request.description());
        return ideas.save(idea);
    }
}
