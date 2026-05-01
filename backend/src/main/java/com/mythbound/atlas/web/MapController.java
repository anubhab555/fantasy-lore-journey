package com.mythbound.atlas.web;

import com.mythbound.atlas.service.AtlasQueryService;
import com.mythbound.atlas.web.dto.LocationDetailDto;
import com.mythbound.atlas.web.dto.WorldMapDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/maps")
public class MapController {

    private final AtlasQueryService atlasQueryService;

    public MapController(AtlasQueryService atlasQueryService) {
        this.atlasQueryService = atlasQueryService;
    }

    @GetMapping("/{worldSlug}")
    WorldMapDto worldMap(@PathVariable String worldSlug) {
        return atlasQueryService.getWorldMap(worldSlug);
    }

    @GetMapping("/{worldSlug}/locations/{locationSlug}")
    LocationDetailDto location(@PathVariable String worldSlug, @PathVariable String locationSlug) {
        return atlasQueryService.getLocation(worldSlug, locationSlug);
    }
}

