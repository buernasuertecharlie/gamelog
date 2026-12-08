package com.gamelog.api.game;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface GameRepository extends JpaRepository<Game, Long> {

    Optional<Game> findByProviderAndExternalId(String provider, Long externalId);

    List<Game> findByProviderAndExternalIdIn(String provider, Collection<Long> externalIds);
}
