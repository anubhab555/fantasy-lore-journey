package com.mythbound.atlas.web;

import com.mythbound.atlas.service.NoteService;
import com.mythbound.atlas.web.dto.CreateNoteRequest;
import com.mythbound.atlas.web.dto.NoteDto;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/notes")
public class NoteController {

    private final NoteService noteService;

    public NoteController(NoteService noteService) {
        this.noteService = noteService;
    }

    @PostMapping
    NoteDto create(@Valid @RequestBody CreateNoteRequest request) {
        return noteService.create(request);
    }
}

