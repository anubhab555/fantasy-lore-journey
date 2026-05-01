package com.mythbound.atlas.web.dto;

import java.util.List;

public record LocationDetailDto(
        MapLocationDto location,
        List<LoreCardDto> loreCards,
        List<NoteDto> notes) {
}

