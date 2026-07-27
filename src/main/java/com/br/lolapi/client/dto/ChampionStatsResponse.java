package com.br.lolapi.client.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ChampionStatsResponse(

        Integer hp,

        @JsonProperty("hpperlevel")
        Integer hpPerLevel,

        Integer mp,

        @JsonProperty("mpperlevel")
        Integer mpPerLevel,

        @JsonProperty("movespeed")
        Integer moveSpeed,

        Integer armor,

        @JsonProperty("armorperlevel")
        Double armorPerLevel,

        @JsonProperty("spellblock")
        Integer spellBlock,

        @JsonProperty("spellblockperlevel")
        Double spellBlockPerLevel,

        @JsonProperty("attackrange")
        Integer attackRange,

        @JsonProperty("hpregen")
        Double hpRegen,

        @JsonProperty("hpregenperlevel")
        Double hpRegenPerLevel,

        @JsonProperty("mpregen")
        Integer mpRegen,

        @JsonProperty("mpregenperlevel")
        Double mpRegenPerLevel,

        Integer crit,

        @JsonProperty("critperlevel")
        Integer critPerLevel,

        @JsonProperty("attackdamage")
        Integer attackDamage,

        @JsonProperty("attackdamageperlevel")
        Integer  attackDamagePerLevel,

        @JsonProperty("attackspeedperlevel")
        Double attackSpeedPerLevel,

        @JsonProperty("attackspeed")
        Double attackSpeed

) {
}