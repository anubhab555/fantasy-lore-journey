package com.mythbound.atlas.web.dto;

import jakarta.validation.constraints.NotBlank;

public record LoreRecapRequest(
        @NotBlank String worldSlug,
        String prompt) {
}

