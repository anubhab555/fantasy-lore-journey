package com.mythbound.atlas.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.math.BigDecimal;

@Entity
@Table(name = "map_locations")
public class MapLocation extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "map_id")
    private WorldMap map;

    @Column(nullable = false, length = 80)
    private String slug;

    @Column(nullable = false, length = 160)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(name = "location_kind", nullable = false, length = 40)
    private LocationKind kind;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal xPercent;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal yPercent;

    @Column(columnDefinition = "TEXT")
    private String polygonPoints;

    @Column(nullable = false)
    private int spoilerOrder;

    @Column(nullable = false)
    private int displayOrder;

    protected MapLocation() {
    }

    public MapLocation(WorldMap map, String slug, String name, LocationKind kind, double xPercent, double yPercent,
            String polygonPoints, int spoilerOrder, int displayOrder) {
        this.map = map;
        this.slug = slug;
        this.name = name;
        this.kind = kind;
        this.xPercent = BigDecimal.valueOf(xPercent);
        this.yPercent = BigDecimal.valueOf(yPercent);
        this.polygonPoints = polygonPoints;
        this.spoilerOrder = spoilerOrder;
        this.displayOrder = displayOrder;
    }

    public WorldMap getMap() {
        return map;
    }

    public String getSlug() {
        return slug;
    }

    public String getName() {
        return name;
    }

    public LocationKind getKind() {
        return kind;
    }

    public BigDecimal getXPercent() {
        return xPercent;
    }

    public BigDecimal getYPercent() {
        return yPercent;
    }

    public String getPolygonPoints() {
        return polygonPoints;
    }

    public int getSpoilerOrder() {
        return spoilerOrder;
    }

    public int getDisplayOrder() {
        return displayOrder;
    }
}

