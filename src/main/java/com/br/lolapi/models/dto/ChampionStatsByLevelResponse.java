package com.br.lolapi.models.dto;

public record ChampionStatsByLevelResponse(
        String name,
        Integer level,
        Double hp,
        Double mp,
        Integer moveSpeed,
        Double armor,
        Double spellBlock,
        Integer attackRange,
        Double hpRegen,
        Double mpRegen,
        Double crit,
        Double attackDamage,
        Double attackSpeed
) {
}
