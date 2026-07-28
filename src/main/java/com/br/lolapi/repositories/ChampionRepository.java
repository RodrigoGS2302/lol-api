package com.br.lolapi.repositories;

import com.br.lolapi.models.entity.Champion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ChampionRepository extends JpaRepository <Champion, Long> {

    Optional<Champion> findByNameIgnoreCase(String name);


}
