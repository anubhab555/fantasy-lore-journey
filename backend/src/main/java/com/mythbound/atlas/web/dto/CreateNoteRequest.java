package com.mythbound.atlas.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateNoteRequest(
        @NotBlank String worldSlug,
        Long entryId,
        Long locationId,
        @NotBlank @Size(max = 180) String title,
        @NotBlank String body,
        @NotNull Integer spoilerOrder) {
}

