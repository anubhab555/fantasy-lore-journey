package com.mythbound.atlas.web.dto;

import java.util.List;

public record WorldDto(
        Long id,
        String slug,
        String name,
        String category,
        String tagline,
        String accentColor,
        int displayOrder,
        int progressPercent,
        int unlockedSpoilerOrder,
        List<JourneyEntryDto> entries) {
}

