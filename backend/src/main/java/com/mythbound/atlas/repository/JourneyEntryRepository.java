package com.mythbound.atlas.repository;

import com.mythbound.atlas.domain.JourneyEntry;
import com.mythbound.atlas.domain.World;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JourneyEntryRepository extends JpaRepository<JourneyEntry, Long> {

    List<JourneyEntry> findByWorldOrderBySequenceIndexAsc(World world);

    List<JourneyEntry> findByWorld_SlugOrderBySequenceIndexAsc(String slug);
}
