package com.gamelog.api.review;

//proyeccion consulta agregada (juego)

public interface GameRatingStats {
    Double getAvgRating();
    Long getRatingCount();
    Long getReviewCount();
}
