package com.br.lolapi.repositories;

import com.br.lolapi.models.entity.Champion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ChampionRepository extends JpaRepository <Champion, Long> {
}
