package com.mythbound.atlas.service;

import com.mythbound.atlas.domain.EntryStatus;
import com.mythbound.atlas.domain.JourneyEntry;
import com.mythbound.atlas.domain.LoreCard;
import java.util.Collection;

public class SpoilerPolicy {

    public int unlockedOrder(Collection<JourneyEntry> entries) {
        return entries.stream()
                .filter(entry -> entry.getStatus() == EntryStatus.COMPLETED
                        || entry.getStatus() == EntryStatus.IN_PROGRESS)
                .mapToInt(JourneyEntry::getSpoilerOrder)
                .max()
                .orElse(0);
    }

    public boolean isUnlocked(LoreCard card, int unlockedOrder) {
        return card.getSpoilerOrder() <= unlockedOrder;
    }
}

