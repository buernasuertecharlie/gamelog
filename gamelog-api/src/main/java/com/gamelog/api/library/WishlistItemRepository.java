package com.gamelog.api.library;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WishlistItemRepository extends JpaRepository<WishlistItem, Long> {

    boolean existsByUserIdAndGameId(Long userId, Long gameId);

    @EntityGraph(attributePaths = {"game"})
    Page<WishlistItem> findByUserId(Long userId, Pageable pageable);

    long countByUserId(Long userId);
    long deleteByUserIdAndGameId(Long userId, Long gameId);
}