package com.mythbound.atlas.repository;

import com.mythbound.atlas.domain.World;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorldRepository extends JpaRepository<World, Long> {

    Optional<World> findBySlug(String slug);

    List<World> findAllByOrderByDisplayOrderAsc();
}

