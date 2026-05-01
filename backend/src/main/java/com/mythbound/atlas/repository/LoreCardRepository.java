package com.mythbound.atlas.repository;

import com.mythbound.atlas.domain.LoreCard;
import com.mythbound.atlas.domain.MapLocation;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoreCardRepository extends JpaRepository<LoreCard, Long> {

    List<LoreCard> findByLocationOrderBySpoilerOrderAsc(MapLocation location);

    List<LoreCard> findByLocation_Map_World_SlugAndSpoilerOrderLessThanEqualOrderBySpoilerOrderAsc(
            String worldSlug, int spoilerOrder);

    long countByLocation_Map_World_SlugAndSpoilerOrderGreaterThan(String worldSlug, int spoilerOrder);
}
