package com.mythbound.atlas.web;

import com.mythbound.atlas.service.LoreMemoryService;
import com.mythbound.atlas.web.dto.LoreRecapDto;
import com.mythbound.atlas.web.dto.LoreRecapRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/lore-memory")
public class LoreMemoryController {

    private final LoreMemoryService loreMemoryService;

    public LoreMemoryController(LoreMemoryService loreMemoryService) {
        this.loreMemoryService = loreMemoryService;
    }

    @PostMapping("/recap")
    LoreRecapDto recap(@Valid @RequestBody LoreRecapRequest request) {
        return loreMemoryService.recap(request);
    }
}

