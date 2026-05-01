package com.mythbound.atlas.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.Instant;

@Entity
@Table(name = "memory_cards")
public class MemoryCard {

    @jakarta.persistence.Id
    @jakarta.persistence.GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "world_id")
    private World world;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "entry_id")
    private JourneyEntry entry;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "location_id")
    private MapLocation location;

    @Column(nullable = false, length = 180)
    private String title;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String body;

    @Column(nullable = false)
    private int spoilerOrder;

    @Column(nullable = false)
    private Instant createdAt = Instant.now();

    protected MemoryCard() {
    }

    public MemoryCard(World world, JourneyEntry entry, MapLocation location, String title, String body, int spoilerOrder) {
        this.world = world;
        this.entry = entry;
        this.location = location;
        this.title = title;
        this.body = body;
        this.spoilerOrder = spoilerOrder;
    }

    public World getWorld() {
        return world;
    }

    public String getTitle() {
        return title;
    }

    public String getBody() {
        return body;
    }

    public int getSpoilerOrder() {
        return spoilerOrder;
    }
}

