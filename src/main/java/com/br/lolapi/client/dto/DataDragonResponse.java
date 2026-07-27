package com.br.lolapi.client.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DataDragonResponse(
        Map<String, ChampionResponse> data
) {
}
