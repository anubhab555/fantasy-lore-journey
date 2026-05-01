package com.mythbound.atlas.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "journey_entries")
public class JourneyEntry extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "world_id")
    private World world;

    @Column(nullable = false, length = 220)
    private String title;

    @Column(length = 220)
    private String subtitle;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 40)
    private MediaType mediaType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 40)
    private EntryStatus status;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 40)
    private OwnershipStatus ownershipStatus;

    @Column(nullable = false)
    private int sequenceIndex;

    @Column(nullable = false)
    private int spoilerOrder;

    private Integer currentUnit;

    private Integer totalUnits;

    @Column(length = 180)
    private String progressLabel;

    @Column(nullable = false)
    private boolean optionalEntry;

    protected JourneyEntry() {
    }

    public JourneyEntry(World world, String title, String subtitle, MediaType mediaType, EntryStatus status,
            OwnershipStatus ownershipStatus, int sequenceIndex, int spoilerOrder, Integer currentUnit,
            Integer totalUnits, String progressLabel, boolean optionalEntry) {
        this.world = world;
        this.title = title;
        this.subtitle = subtitle;
        this.mediaType = mediaType;
        this.status = status;
        this.ownershipStatus = ownershipStatus;
        this.sequenceIndex = sequenceIndex;
        this.spoilerOrder = spoilerOrder;
        this.currentUnit = currentUnit;
        this.totalUnits = totalUnits;
        this.progressLabel = progressLabel;
        this.optionalEntry = optionalEntry;
    }

    public void updateProgress(EntryStatus status, Integer currentUnit, String progressLabel) {
        this.status = status;
        this.currentUnit = currentUnit;
        this.progressLabel = progressLabel;
    }

    public World getWorld() {
        return world;
    }

    public String getTitle() {
        return title;
    }

    public String getSubtitle() {
        return subtitle;
    }

    public MediaType getMediaType() {
        return mediaType;
    }

    public EntryStatus getStatus() {
        return status;
    }

    public OwnershipStatus getOwnershipStatus() {
        return ownershipStatus;
    }

    public int getSequenceIndex() {
        return sequenceIndex;
    }

    public int getSpoilerOrder() {
        return spoilerOrder;
    }

    public Integer getCurrentUnit() {
        return currentUnit;
    }

    public Integer getTotalUnits() {
        return totalUnits;
    }

    public String getProgressLabel() {
        return progressLabel;
    }

    public boolean isOptionalEntry() {
        return optionalEntry;
    }
}

