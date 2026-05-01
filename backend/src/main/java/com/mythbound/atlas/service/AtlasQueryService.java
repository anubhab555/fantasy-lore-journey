package com.mythbound.atlas.service;

import com.mythbound.atlas.domain.EntryStatus;
import com.mythbound.atlas.domain.JourneyEntry;
import com.mythbound.atlas.domain.LoreCard;
import com.mythbound.atlas.domain.MapLocation;
import com.mythbound.atlas.domain.Note;
import com.mythbound.atlas.domain.World;
import com.mythbound.atlas.domain.WorldMap;
import com.mythbound.atlas.repository.JourneyEntryRepository;
import com.mythbound.atlas.repository.LoreCardRepository;
import com.mythbound.atlas.repository.MapLocationRepository;
import com.mythbound.atlas.repository.NoteRepository;
import com.mythbound.atlas.repository.WorldMapRepository;
import com.mythbound.atlas.repository.WorldRepository;
import com.mythbound.atlas.web.dto.LocationDetailDto;
import com.mythbound.atlas.web.dto.LoreCardDto;
import com.mythbound.atlas.web.dto.MapLocationDto;
import com.mythbound.atlas.web.dto.WorldDto;
import com.mythbound.atlas.web.dto.WorldMapDto;
import java.util.Comparator;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class AtlasQueryService {

    private final WorldRepository worldRepository;
    private final JourneyEntryRepository journeyEntryRepository;
    private final WorldMapRepository worldMapRepository;
    private final MapLocationRepository mapLocationRepository;
    private final LoreCardRepository loreCardRepository;
    private final NoteRepository noteRepository;
    private final SpoilerPolicy spoilerPolicy = new SpoilerPolicy();
    private final AtlasMapper mapper = new AtlasMapper();

    public AtlasQueryService(WorldRepository worldRepository, JourneyEntryRepository journeyEntryRepository,
            WorldMapRepository worldMapRepository, MapLocationRepository mapLocationRepository,
            LoreCardRepository loreCardRepository, NoteRepository noteRepository) {
        this.worldRepository = worldRepository;
        this.journeyEntryRepository = journeyEntryRepository;
        this.worldMapRepository = worldMapRepository;
        this.mapLocationRepository = mapLocationRepository;
        this.loreCardRepository = loreCardRepository;
        this.noteRepository = noteRepository;
    }

    public List<WorldDto> listWorlds() {
        return worldRepository.findAllByOrderByDisplayOrderAsc().stream()
                .map(this::toWorldDto)
                .toList();
    }

    public WorldDto getWorld(String worldSlug) {
        return toWorldDto(findWorld(worldSlug));
    }

    public WorldMapDto getWorldMap(String worldSlug) {
        WorldMap map = worldMapRepository.findByWorld_Slug(worldSlug)
                .orElseThrow(() -> new ResourceNotFoundException("Map not found for world: " + worldSlug));
        List<JourneyEntry> entries = journeyEntryRepository.findByWorldOrderBySequenceIndexAsc(map.getWorld());
        int unlockedOrder = spoilerPolicy.unlockedOrder(entries);
        List<MapLocationDto> locations = mapLocationRepository.findByMapOrderByDisplayOrderAsc(map).stream()
                .map(location -> mapper.toMapLocation(location, previewFor(location, unlockedOrder)))
                .toList();

        return new WorldMapDto(
                map.getId(),
                map.getSlug(),
                map.getWorld().getSlug(),
                map.getWorld().getName(),
                map.getTitle(),
                map.getSubtitle(),
                map.getArtStyle(),
                unlockedOrder,
                locations);
    }

    public LocationDetailDto getLocation(String worldSlug, String locationSlug) {
        MapLocation location = mapLocationRepository.findByMap_World_SlugAndSlug(worldSlug, locationSlug)
                .orElseThrow(() -> new ResourceNotFoundException("Location not found: " + locationSlug));
        List<JourneyEntry> entries = journeyEntryRepository.findByWorldOrderBySequenceIndexAsc(location.getMap().getWorld());
        int unlockedOrder = spoilerPolicy.unlockedOrder(entries);

        List<LoreCardDto> cards = loreCardRepository.findByLocationOrderBySpoilerOrderAsc(location).stream()
                .map(card -> mapper.toLoreCard(card, spoilerPolicy.isUnlocked(card, unlockedOrder)))
                .toList();
        List<Note> unlockedNotes = noteRepository
                .findByWorldAndSpoilerOrderLessThanEqualOrderByUpdatedAtDesc(location.getMap().getWorld(), unlockedOrder)
                .stream()
                .filter(note -> note.getLocation() != null && note.getLocation().getId().equals(location.getId()))
                .toList();

        return new LocationDetailDto(mapper.toMapLocation(location, previewFor(location, unlockedOrder)), cards,
                unlockedNotes.stream().map(mapper::toNote).toList());
    }

    private WorldDto toWorldDto(World world) {
        List<JourneyEntry> entries = journeyEntryRepository.findByWorldOrderBySequenceIndexAsc(world);
        int unlockedOrder = spoilerPolicy.unlockedOrder(entries);
        return mapper.toWorld(world, entries, progressPercent(entries), unlockedOrder);
    }

    private LoreCardDto previewFor(MapLocation location, int unlockedOrder) {
        return loreCardRepository.findByLocationOrderBySpoilerOrderAsc(location).stream()
                .min(Comparator.comparingInt(LoreCard::getSpoilerOrder))
                .map(card -> mapper.toLoreCard(card, spoilerPolicy.isUnlocked(card, unlockedOrder)))
                .orElse(new LoreCardDto(null, location.getName(), "No lore has been recorded here yet.", false,
                        location.getSpoilerOrder(), List.of(), List.of(), List.of()));
    }

    private int progressPercent(List<JourneyEntry> entries) {
        List<JourneyEntry> required = entries.stream()
                .filter(entry -> !entry.isOptionalEntry())
                .toList();
        if (required.isEmpty()) {
            return 0;
        }
        double score = required.stream()
                .mapToDouble(entry -> {
                    if (entry.getStatus() == EntryStatus.COMPLETED) {
                        return 1.0;
                    }
                    if (entry.getStatus() == EntryStatus.IN_PROGRESS) {
                        return 0.5;
                    }
                    return 0.0;
                })
                .sum();
        return (int) Math.round((score / required.size()) * 100);
    }

    private World findWorld(String slug) {
        return worldRepository.findBySlug(slug)
                .orElseThrow(() -> new ResourceNotFoundException("World not found: " + slug));
    }
}

