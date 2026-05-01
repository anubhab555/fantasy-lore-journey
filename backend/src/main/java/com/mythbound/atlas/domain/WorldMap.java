package com.mythbound.atlas.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "world_maps")
public class WorldMap extends BaseEntity {

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "world_id")
    private World world;

    @Column(nullable = false, unique = true, length = 80)
    private String slug;

    @Column(nullable = false, length = 180)
    private String title;

    @Column(nullable = false)
    private String subtitle;

    @Column(nullable = false)
    private String artStyle;

    protected WorldMap() {
    }

    public WorldMap(World world, String slug, String title, String subtitle, String artStyle) {
        this.world = world;
        this.slug = slug;
        this.title = title;
        this.subtitle = subtitle;
        this.artStyle = artStyle;
    }

    public World getWorld() {
        return world;
    }

    public String getSlug() {
        return slug;
    }

    public String getTitle() {
        return title;
    }

    public String getSubtitle() {
        return subtitle;
    }

    public String getArtStyle() {
        return artStyle;
    }
}

