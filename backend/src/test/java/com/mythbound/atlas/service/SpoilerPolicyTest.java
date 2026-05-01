package com.mythbound.atlas.service;

import static org.assertj.core.api.Assertions.assertThat;

import com.mythbound.atlas.domain.EntryStatus;
import com.mythbound.atlas.domain.JourneyEntry;
import com.mythbound.atlas.domain.LoreCard;
import com.mythbound.atlas.domain.MediaType;
import com.mythbound.atlas.domain.OwnershipStatus;
import com.mythbound.atlas.domain.World;
import java.util.List;
import org.junit.jupiter.api.Test;

class SpoilerPolicyTest {

    private final SpoilerPolicy policy = new SpoilerPolicy();

    @Test
    void lockedWorldUnlocksNothingWhenNotStarted() {
        World world = new World("asoiaf", "A Song of Ice and Fire", "Books", "Winter is coming later.", "#8aa0b8", 1);
        JourneyEntry ownedButNotStarted = entry(world, EntryStatus.NOT_STARTED, 1);

        int unlockedOrder = policy.unlockedOrder(List.of(ownedButNotStarted));

        assertThat(unlockedOrder).isZero();
        assertThat(policy.isUnlocked(card(1), unlockedOrder)).isFalse();
    }

    @Test
    void inProgressEntryUnlocksItsCurrentPath() {
        World world = new World("harry-potter", "Harry Potter", "Books", "Wizarding years.", "#b08a32", 1);
        JourneyEntry completed = entry(world, EntryStatus.COMPLETED, 3);
        JourneyEntry inProgress = entry(world, EntryStatus.IN_PROGRESS, 4);
        JourneyEntry future = entry(world, EntryStatus.NOT_STARTED, 5);

        int unlockedOrder = policy.unlockedOrder(List.of(completed, inProgress, future));

        assertThat(unlockedOrder).isEqualTo(4);
        assertThat(policy.isUnlocked(card(4), unlockedOrder)).isTrue();
        assertThat(policy.isUnlocked(card(5), unlockedOrder)).isFalse();
    }

    private JourneyEntry entry(World world, EntryStatus status, int spoilerOrder) {
        return new JourneyEntry(world, "Entry " + spoilerOrder, null, MediaType.BOOK, status, OwnershipStatus.OWNED,
                spoilerOrder, spoilerOrder, null, null, null, false);
    }

    private LoreCard card(int spoilerOrder) {
        return new LoreCard(null, "Card " + spoilerOrder, "Teaser", "Unlocked", null, null, null, spoilerOrder);
    }
}

