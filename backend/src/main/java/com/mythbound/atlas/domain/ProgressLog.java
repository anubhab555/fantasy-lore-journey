package com.mythbound.atlas.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.Instant;

@Entity
@Table(name = "progress_logs")
public class ProgressLog {

    @jakarta.persistence.Id
    @jakarta.persistence.GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "entry_id")
    private JourneyEntry entry;

    @Enumerated(EnumType.STRING)
    @Column(length = 40)
    private EntryStatus fromStatus;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 40)
    private EntryStatus toStatus;

    @Column(length = 180)
    private String progressLabel;

    @Column(nullable = false)
    private Instant createdAt = Instant.now();

    protected ProgressLog() {
    }

    public ProgressLog(JourneyEntry entry, EntryStatus fromStatus, EntryStatus toStatus, String progressLabel) {
        this.entry = entry;
        this.fromStatus = fromStatus;
        this.toStatus = toStatus;
        this.progressLabel = progressLabel;
    }

    public Long getId() {
        return id;
    }
}

