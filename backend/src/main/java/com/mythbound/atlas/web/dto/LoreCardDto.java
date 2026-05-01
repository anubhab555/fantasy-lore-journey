package com.mythbound.atlas.web.dto;

import java.util.List;

public record LoreCardDto(
        Long id,
        String title,
        String summary,
        boolean locked,
        int spoilerOrder,
        List<String> factions,
        List<String> characters,
        List<String> events) {
}

