package com.mythbound.atlas.web.dto;

import java.util.List;

public record WorldMapDto(
        Long id,
        String slug,
        String worldSlug,
        String worldName,
        String title,
        String subtitle,
        String artStyle,
        int unlockedSpoilerOrder,
        List<MapLocationDto> locations) {
}

