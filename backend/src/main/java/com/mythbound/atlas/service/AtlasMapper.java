package com.mythbound.atlas.service;

import com.mythbound.atlas.domain.JourneyEntry;
import com.mythbound.atlas.domain.LoreCard;
import com.mythbound.atlas.domain.MapLocation;
import com.mythbound.atlas.domain.Note;
import com.mythbound.atlas.domain.World;
import com.mythbound.atlas.web.dto.JourneyEntryDto;
import com.mythbound.atlas.web.dto.LoreCardDto;
import com.mythbound.atlas.web.dto.MapLocationDto;
import com.mythbound.atlas.web.dto.NoteDto;
import com.mythbound.atlas.web.dto.WorldDto;
import java.util.Arrays;
import java.util.List;

class AtlasMapper {

    JourneyEntryDto toJourneyEntry(JourneyEntry entry) {
        return new JourneyEntryDto(
                entry.getId(),
                entry.getTitle(),
                entry.getSubtitle(),
                entry.getMediaType(),
                entry.getStatus(),
                entry.getOwnershipStatus(),
                entry.getSequenceIndex(),
                entry.getSpoilerOrder(),
                entry.getCurrentUnit(),
                entry.getTotalUnits(),
                entry.getProgressLabel(),
                entry.isOptionalEntry());
    }

    WorldDto toWorld(World world, List<JourneyEntry> entries, int progressPercent, int unlockedOrder) {
        return new WorldDto(
                world.getId(),
                world.getSlug(),
                world.getName(),
                world.getCategory(),
                world.getTagline(),
                world.getAccentColor(),
                world.getDisplayOrder(),
                progressPercent,
                unlockedOrder,
                entries.stream().map(this::toJourneyEntry).toList());
    }

    MapLocationDto toMapLocation(MapLocation location, LoreCardDto preview) {
        return new MapLocationDto(
                location.getId(),
                location.getSlug(),
                location.getName(),
                location.getKind(),
                location.getXPercent(),
                location.getYPercent(),
                location.getPolygonPoints(),
                location.getSpoilerOrder(),
                location.getDisplayOrder(),
                preview);
    }

    LoreCardDto toLoreCard(LoreCard card, boolean unlocked) {
        return new LoreCardDto(
                card.getId(),
                card.getTitle(),
                unlocked ? card.getUnlockedSummary() : card.getTeaserSummary(),
                !unlocked,
                card.getSpoilerOrder(),
                unlocked ? split(card.getFactions()) : List.of(),
                unlocked ? split(card.getCharacters()) : List.of(),
                unlocked ? split(card.getEvents()) : List.of());
    }

    NoteDto toNote(Note note) {
        return new NoteDto(note.getId(), note.getTitle(), note.getBody(), note.getSpoilerOrder(), note.getCreatedAt());
    }

    private List<String> split(String value) {
        if (value == null || value.isBlank()) {
            return List.of();
        }
        return Arrays.stream(value.split("\\|"))
                .map(String::trim)
                .filter(item -> !item.isBlank())
                .toList();
    }
}

