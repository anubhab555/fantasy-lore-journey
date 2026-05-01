package com.mythbound.atlas.web.dto;

public record LoreRecapDto(
        String worldSlug,
        String title,
        String summary,
        int sourceCount,
        long lockedSourceCount) {
}

