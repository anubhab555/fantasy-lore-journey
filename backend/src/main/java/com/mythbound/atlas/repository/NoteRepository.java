package com.mythbound.atlas.repository;

import com.mythbound.atlas.domain.Note;
import com.mythbound.atlas.domain.World;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NoteRepository extends JpaRepository<Note, Long> {

    List<Note> findByWorldAndSpoilerOrderLessThanEqualOrderByUpdatedAtDesc(World world, int spoilerOrder);
}

