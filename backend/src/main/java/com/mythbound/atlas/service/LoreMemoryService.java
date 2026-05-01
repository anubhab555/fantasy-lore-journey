package com.mythbound.atlas.service;

import com.mythbound.atlas.domain.JourneyEntry;
import com.mythbound.atlas.domain.LoreCard;
import com.mythbound.atlas.domain.MemoryCard;
import com.mythbound.atlas.domain.Note;
import com.mythbound.atlas.domain.World;
import com.mythbound.atlas.repository.JourneyEntryRepository;
import com.mythbound.atlas.repository.LoreCardRepository;
import com.mythbound.atlas.repository.MemoryCardRepository;
import com.mythbound.atlas.repository.NoteRepository;
import com.mythbound.atlas.repository.WorldRepository;
import com.mythbound.atlas.web.dto.LoreRecapDto;
import com.mythbound.atlas.web.dto.LoreRecapRequest;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class LoreMemoryService {

    private final WorldRepository worldRepository;
    private final JourneyEntryRepository journeyEntryRepository;
    private final LoreCardRepository loreCardRepository;
    private final NoteRepository noteRepository;
    private final MemoryCardRepository memoryCardRepository;
    private final SpoilerPolicy spoilerPolicy = new SpoilerPolicy();

    public LoreMemoryService(WorldRepository worldRepository, JourneyEntryRepository journeyEntryRepository,
            LoreCardRepository loreCardRepository, NoteRepository noteRepository,
            MemoryCardRepository memoryCardRepository) {
        this.worldRepository = worldRepository;
        this.journeyEntryRepository = journeyEntryRepository;
        this.loreCardRepository = loreCardRepository;
        this.noteRepository = noteRepository;
        this.memoryCardRepository = memoryCardRepository;
    }

    public LoreRecapDto recap(LoreRecapRequest request) {
        World world = worldRepository.findBySlug(request.worldSlug())
                .orElseThrow(() -> new ResourceNotFoundException("World not found: " + request.worldSlug()));
        List<JourneyEntry> entries = journeyEntryRepository.findByWorldOrderBySequenceIndexAsc(world);
        int unlockedOrder = spoilerPolicy.unlockedOrder(entries);
        List<LoreCard> loreCards = loreCardRepository
                .findByLocation_Map_World_SlugAndSpoilerOrderLessThanEqualOrderBySpoilerOrderAsc(
                        world.getSlug(), unlockedOrder);
        List<Note> notes = noteRepository.findByWorldAndSpoilerOrderLessThanEqualOrderByUpdatedAtDesc(world,
                unlockedOrder);
        List<MemoryCard> memories = memoryCardRepository.findByWorldAndSpoilerOrderLessThanEqualOrderByCreatedAtDesc(
                world, unlockedOrder);
        long lockedCount = loreCardRepository.countByLocation_Map_World_SlugAndSpoilerOrderGreaterThan(world.getSlug(),
                unlockedOrder);

        String summary = buildSummary(world, request.prompt(), loreCards, notes, memories, unlockedOrder);
        return new LoreRecapDto(world.getSlug(), "Spoiler-safe recap for " + world.getName(), summary,
                loreCards.size() + notes.size() + memories.size(), lockedCount);
    }

    private String buildSummary(World world, String prompt, List<LoreCard> loreCards, List<Note> notes,
            List<MemoryCard> memories, int unlockedOrder) {
        if (loreCards.isEmpty() && notes.isEmpty() && memories.isEmpty()) {
            return "You have not unlocked deep lore for " + world.getName()
                    + " yet. The atlas will stay in teaser mode until your tracker moves into that path.";
        }

        StringBuilder builder = new StringBuilder();
        builder.append("Unlocked through spoiler order ").append(unlockedOrder).append(". ");
        if (prompt != null && !prompt.isBlank()) {
            builder.append("Prompt focus: ").append(prompt).append(" ");
        }
        loreCards.stream().limit(3).forEach(card -> builder.append(card.getTitle()).append(": ")
                .append(card.getUnlockedSummary()).append(" "));
        notes.stream().limit(2).forEach(note -> builder.append("Your note, ").append(note.getTitle()).append(": ")
                .append(note.getBody()).append(" "));
        memories.stream().limit(2).forEach(memory -> builder.append("Memory, ").append(memory.getTitle()).append(": ")
                .append(memory.getBody()).append(" "));
        return builder.toString().trim();
    }
}

