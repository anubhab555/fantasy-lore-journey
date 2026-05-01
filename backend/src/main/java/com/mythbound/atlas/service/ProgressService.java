package com.mythbound.atlas.service;

import com.mythbound.atlas.domain.EntryStatus;
import com.mythbound.atlas.domain.JourneyEntry;
import com.mythbound.atlas.domain.ProgressLog;
import com.mythbound.atlas.repository.JourneyEntryRepository;
import com.mythbound.atlas.repository.ProgressLogRepository;
import com.mythbound.atlas.web.dto.JourneyEntryDto;
import com.mythbound.atlas.web.dto.UpdateProgressRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class ProgressService {

    private final JourneyEntryRepository journeyEntryRepository;
    private final ProgressLogRepository progressLogRepository;
    private final AtlasMapper mapper = new AtlasMapper();

    public ProgressService(JourneyEntryRepository journeyEntryRepository, ProgressLogRepository progressLogRepository) {
        this.journeyEntryRepository = journeyEntryRepository;
        this.progressLogRepository = progressLogRepository;
    }

    @Transactional
    public JourneyEntryDto updateProgress(Long entryId, UpdateProgressRequest request) {
        JourneyEntry entry = journeyEntryRepository.findById(entryId)
                .orElseThrow(() -> new ResourceNotFoundException("Journey entry not found: " + entryId));
        EntryStatus from = entry.getStatus();
        entry.updateProgress(request.status(), request.currentUnit(), request.progressLabel());
        progressLogRepository.save(new ProgressLog(entry, from, request.status(), request.progressLabel()));
        return mapper.toJourneyEntry(entry);
    }
}

