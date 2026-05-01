package com.mythbound.atlas.service;

import com.mythbound.atlas.domain.JourneyEntry;
import com.mythbound.atlas.domain.MapLocation;
import com.mythbound.atlas.domain.Note;
import com.mythbound.atlas.domain.World;
import com.mythbound.atlas.repository.JourneyEntryRepository;
import com.mythbound.atlas.repository.MapLocationRepository;
import com.mythbound.atlas.repository.NoteRepository;
import com.mythbound.atlas.repository.WorldRepository;
import com.mythbound.atlas.web.dto.CreateNoteRequest;
import com.mythbound.atlas.web.dto.NoteDto;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class NoteService {

    private final WorldRepository worldRepository;
    private final JourneyEntryRepository journeyEntryRepository;
    private final MapLocationRepository mapLocationRepository;
    private final NoteRepository noteRepository;
    private final AtlasMapper mapper = new AtlasMapper();

    public NoteService(WorldRepository worldRepository, JourneyEntryRepository journeyEntryRepository,
            MapLocationRepository mapLocationRepository, NoteRepository noteRepository) {
        this.worldRepository = worldRepository;
        this.journeyEntryRepository = journeyEntryRepository;
        this.mapLocationRepository = mapLocationRepository;
        this.noteRepository = noteRepository;
    }

    @Transactional
    public NoteDto create(CreateNoteRequest request) {
        World world = worldRepository.findBySlug(request.worldSlug())
                .orElseThrow(() -> new ResourceNotFoundException("World not found: " + request.worldSlug()));
        JourneyEntry entry = request.entryId() == null ? null : journeyEntryRepository.findById(request.entryId())
                .orElseThrow(() -> new ResourceNotFoundException("Journey entry not found: " + request.entryId()));
        MapLocation location = request.locationId() == null ? null : mapLocationRepository.findById(request.locationId())
                .orElseThrow(() -> new ResourceNotFoundException("Map location not found: " + request.locationId()));
        Note note = new Note(world, entry, location, request.title(), request.body(), request.spoilerOrder());
        return mapper.toNote(noteRepository.save(note));
    }
}

