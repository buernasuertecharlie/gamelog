package com.gamelog.api.library;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LibraryEntryRepository extends JpaRepository<LibraryEntry, Long> {

    Optional<LibraryEntry> findByUserIdAndGameId(Long userId, Long gameId);

    @EntityGraph(attributePaths = {"game"})
            Page<LibraryEntry> findByUserId(Long userId, Pageable pageable);

    @EntityGraph(attributePaths = {"game"})
    Page<LibraryEntry> findByUserIdAndStatus(Long userId, GameStatus status, Pageable
            pageable);

    long countByUserIdAndStatus(Long userId, GameStatus status);
    long deleteByUserIdAndGameId(Long userId, Long gameId);

}
