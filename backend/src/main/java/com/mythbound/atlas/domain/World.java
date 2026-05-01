package com.mythbound.atlas.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "worlds")
public class World extends BaseEntity {

    @Column(nullable = false, unique = true, length = 80)
    private String slug;

    @Column(nullable = false, length = 160)
    private String name;

    @Column(nullable = false, length = 80)
    private String category;

    @Column(nullable = false)
    private String tagline;

    @Column(nullable = false, length = 24)
    private String accentColor;

    @Column(nullable = false)
    private int displayOrder;

    protected World() {
    }

    public World(String slug, String name, String category, String tagline, String accentColor, int displayOrder) {
        this.slug = slug;
        this.name = name;
        this.category = category;
        this.tagline = tagline;
        this.accentColor = accentColor;
        this.displayOrder = displayOrder;
    }

    public String getSlug() {
        return slug;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getTagline() {
        return tagline;
    }

    public String getAccentColor() {
        return accentColor;
    }

    public int getDisplayOrder() {
        return displayOrder;
    }
}

