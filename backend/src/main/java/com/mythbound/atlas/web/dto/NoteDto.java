package com.mythbound.atlas.web.dto;

import java.time.Instant;

public record NoteDto(
        Long id,
        String title,
        String body,
        int spoilerOrder,
        Instant createdAt) {
}

