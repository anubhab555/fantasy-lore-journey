package com.mythbound.atlas.repository;

import com.mythbound.atlas.domain.MapLocation;
import com.mythbound.atlas.domain.WorldMap;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MapLocationRepository extends JpaRepository<MapLocation, Long> {

    List<MapLocation> findByMapOrderByDisplayOrderAsc(WorldMap map);

    Optional<MapLocation> findByMap_World_SlugAndSlug(String worldSlug, String slug);
}
