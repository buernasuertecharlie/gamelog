package com.gamelog.api.game.provider;

import java.time.LocalDate;

/**
 * Juego tal como lo entrega el proveedor externo, ya normalizado.
 *
 * @param detailed true si incluye la descripción completa (detalle); las búsquedas de RAWG no la traen
 */

public record ProviderGame(long externalId, String name, String slug,
                           String summary, String coverUrl, LocalDate
                           releasedOn, String genres, String platforms,
                           boolean detailed) {

}

