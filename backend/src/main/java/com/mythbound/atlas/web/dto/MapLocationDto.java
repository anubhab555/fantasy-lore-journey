package com.mythbound.atlas.web.dto;

import com.mythbound.atlas.domain.LocationKind;
import java.math.BigDecimal;

public record MapLocationDto(
        Long id,
        String slug,
        String name,
        LocationKind kind,
        BigDecimal xPercent,
        BigDecimal yPercent,
        String polygonPoints,
        int spoilerOrder,
        int displayOrder,
        LoreCardDto preview) {
}

