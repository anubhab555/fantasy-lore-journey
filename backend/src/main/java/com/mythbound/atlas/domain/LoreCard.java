package com.mythbound.atlas.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "lore_cards")
public class LoreCard extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "location_id")
    private MapLocation location;

    @Column(nullable = false, length = 180)
    private String title;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String teaserSummary;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String unlockedSummary;

    @Column(columnDefinition = "TEXT")
    private String factions;

    @Column(columnDefinition = "TEXT")
    private String characters;

    @Column(columnDefinition = "TEXT")
    private String events;

    @Column(nullable = false)
    private int spoilerOrder;

    protected LoreCard() {
    }

    public LoreCard(MapLocation location, String title, String teaserSummary, String unlockedSummary, String factions,
            String characters, String events, int spoilerOrder) {
        this.location = location;
        this.title = title;
        this.teaserSummary = teaserSummary;
        this.unlockedSummary = unlockedSummary;
        this.factions = factions;
        this.characters = characters;
        this.events = events;
        this.spoilerOrder = spoilerOrder;
    }

    public MapLocation getLocation() {
        return location;
    }

    public String getTitle() {
        return title;
    }

    public String getTeaserSummary() {
        return teaserSummary;
    }

    public String getUnlockedSummary() {
        return unlockedSummary;
    }

    public String getFactions() {
        return factions;
    }

    public String getCharacters() {
        return characters;
    }

    public String getEvents() {
        return events;
    }

    public int getSpoilerOrder() {
        return spoilerOrder;
    }
}

