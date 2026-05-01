package com.mythbound.atlas.web;

import com.mythbound.atlas.service.AtlasQueryService;
import com.mythbound.atlas.service.ProgressService;
import com.mythbound.atlas.web.dto.JourneyEntryDto;
import com.mythbound.atlas.web.dto.UpdateProgressRequest;
import com.mythbound.atlas.web.dto.WorldDto;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class JourneyController {

    private final AtlasQueryService atlasQueryService;
    private final ProgressService progressService;

    public JourneyController(AtlasQueryService atlasQueryService, ProgressService progressService) {
        this.atlasQueryService = atlasQueryService;
        this.progressService = progressService;
    }

    @GetMapping("/journeys")
    List<WorldDto> journeys() {
        return atlasQueryService.listWorlds();
    }

    @GetMapping("/journeys/{worldSlug}")
    WorldDto journey(@PathVariable String worldSlug) {
        return atlasQueryService.getWorld(worldSlug);
    }

    @PatchMapping("/entries/{entryId}/progress")
    JourneyEntryDto updateProgress(@PathVariable Long entryId, @Valid @RequestBody UpdateProgressRequest request) {
        return progressService.updateProgress(entryId, request);
    }
}

