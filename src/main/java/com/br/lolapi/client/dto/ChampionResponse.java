package com.br.lolapi.client.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ChampionResponse(
        String id,
        ChampionStatsResponse stats
) {
}
