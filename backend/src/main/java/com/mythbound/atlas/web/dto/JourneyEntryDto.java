package com.mythbound.atlas.web.dto;

import com.mythbound.atlas.domain.EntryStatus;
import com.mythbound.atlas.domain.MediaType;
import com.mythbound.atlas.domain.OwnershipStatus;

public record JourneyEntryDto(
        Long id,
        String title,
        String subtitle,
        MediaType mediaType,
        EntryStatus status,
        OwnershipStatus ownershipStatus,
        int sequenceIndex,
        int spoilerOrder,
        Integer currentUnit,
        Integer totalUnits,
        String progressLabel,
        boolean optionalEntry) {
}

