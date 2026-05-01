package com.mythbound.atlas.repository;

import com.mythbound.atlas.domain.WorldMap;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorldMapRepository extends JpaRepository<WorldMap, Long> {

    Optional<WorldMap> findByWorld_Slug(String slug);
}
