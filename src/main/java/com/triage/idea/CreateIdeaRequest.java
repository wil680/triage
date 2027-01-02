package com.triage.idea;

import jakarta.validation.constraints.NotBlank;

public record CreateIdeaRequest(@NotBlank String title, String description) {}
