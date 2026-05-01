package com.mythbound.atlas.web.dto;

import com.mythbound.atlas.domain.EntryStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UpdateProgressRequest(
        @NotNull EntryStatus status,
        Integer currentUnit,
        @Size(max = 180) String progressLabel) {
}

