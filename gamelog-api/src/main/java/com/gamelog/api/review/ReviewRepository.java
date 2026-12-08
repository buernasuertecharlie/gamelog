package com.gamelog.api.review;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ReviewRepository extends JpaRepository<Review, Long> {

    Optional<Review> findByUserIdAndGameId(Long userId, Long gameId);

    // Las reseñas de un juego con su autor ya cargado

    @EntityGraph(attributePaths = {"user"})
    Page<Review> findByGameId(Long gameId, Pageable pageable);

    // Se ordena en base a la valoración con las mejor valoradas apareciendo al principio

    @Query(value = "select r from Review r join fetch r.user where r.game.id =:gameId " + "order by r.rating desc nulls last, r.createdAt desc", countQuery = "select count(r) from Review r where r.game.id = :gameId")
    Page<Review> findTopByGameId(@Param("gameId") Long gameId, Pageable pageable);

    // reseña de un usuario con el juego cargado

    @EntityGraph(attributePaths = {"game"})
    Page<Review> findByUserId(Long userId, Pageable pageable);

    long deleteByUserIdAndGameId(Long userId, Long gameId);

    @Query("select avg(r.rating) as avgRating, count(r.rating) as ratingCount, count(r) as reviewCount " + "from Review r where r.game.id = :gameId")
    GameRatingStats statsForGame(@Param("gameId") Long gameId);

    @Query("select avg(r.rating) as avgRating, count(r) as reviewCount from Review r where r.user.id = :userId")
    UserReviewStats statsForUser(@Param("userId") Long userId);
}
