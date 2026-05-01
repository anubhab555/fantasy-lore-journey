package com.mythbound.atlas.repository;

import com.mythbound.atlas.domain.MemoryCard;
import com.mythbound.atlas.domain.World;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MemoryCardRepository extends JpaRepository<MemoryCard, Long> {

    List<MemoryCard> findByWorldAndSpoilerOrderLessThanEqualOrderByCreatedAtDesc(World world, int spoilerOrder);
}

