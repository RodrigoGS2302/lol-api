package com.br.lolapi.service;

import com.br.lolapi.client.dto.ChampionResponse;
import com.br.lolapi.client.dto.ChampionStatsResponse;
import com.br.lolapi.models.dto.ChampionStatsByLevelResponse;
import com.br.lolapi.models.entity.Champion;
import com.br.lolapi.repositories.ChampionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ChampionService {

    @Autowired
    private ChampionIntegrationService championIntegrationService;

    @Autowired
    private ChampionRepository championRepository;

    public ChampionResponse findChampion (String champion){

        ChampionResponse championResponse = championIntegrationService.findChampion(champion);

        Champion championEntity = toChampionEntity(championResponse);

        Champion championEntity1 =  championRepository.save(championEntity);

        return championResponse;
    }

    public List<ChampionResponse> findAllChampions(){

        List<Champion> champions = championRepository.findAll();

        List<ChampionResponse> responses = new ArrayList<>();

        for (Champion champion : champions) {

            responses.add(toChampionResponse(champion));
        }

        return responses;

    }

    public ChampionStatsByLevelResponse findStatsByNameAndLevel(String name, Integer level) {

        if (level == null || level < 1 || level > 18) {
            throw new RuntimeException("O nível deve estar entre 1 e 18.");
        }

        Champion champion = championRepository.findByNameIgnoreCase(name)
                .orElseThrow(() -> new RuntimeException("Campeão não encontrado."));

        int levelsGained = level - 1;

        double hp = calculateStat(champion.getHp(), champion.getHpPerLevel(), levelsGained);

        double mp = calculateStat(champion.getMp(), champion.getMpPerLevel(), levelsGained);

        double armor = calculateStat(champion.getArmor(), champion.getArmorPerLevel(), levelsGained);

        double spellBlock = calculateStat(champion.getSpellBlock(), champion.getSpellBlockPerLevel(), levelsGained);

        double hpRegen = calculateStat(champion.getHpRegen(), champion.getHpRegenPerLevel(), levelsGained);

        double mpRegen = calculateStat(champion.getMpRegen(), champion.getMpRegenPerLevel(), levelsGained);

        double crit = calculateStat(champion.getCrit(), champion.getCritPerLevel(), levelsGained);

        double attackDamage = calculateStat(champion.getAttackDamage(), champion.getAttackDamagePerLevel(), levelsGained);

        double attackSpeed = calculateStat(champion.getAttackSpeed(), champion.getAttackSpeedPerLevel(), levelsGained);

        return new ChampionStatsByLevelResponse(
                champion.getName(),
                level,
                hp,
                mp,
                champion.getMoveSpeed(),
                armor,
                spellBlock,
                champion.getAttackRange(),
                hpRegen,
                mpRegen,
                crit,
                attackDamage,
                attackSpeed
        );
    }

    private double calculateStat(
            double initialValue,
            double valuePerLevel,
            int levelsGained
    ) {

        return initialValue + valuePerLevel * levelsGained;
    }

    public Champion toChampionEntity (ChampionResponse championResponse){

        Champion champion = new Champion();

        champion.setName(championResponse.id());

        champion.setHp(championResponse.stats().hp());
        champion.setHpPerLevel(championResponse.stats().hpPerLevel());

        champion.setMp(championResponse.stats().mp());
        champion.setMpPerLevel(championResponse.stats().mpPerLevel());

        champion.setMoveSpeed(championResponse.stats().moveSpeed());

        champion.setArmor(championResponse.stats().armor());
        champion.setArmorPerLevel(championResponse.stats().armorPerLevel());

        champion.setSpellBlock(championResponse.stats().spellBlock());
        champion.setSpellBlockPerLevel(championResponse.stats().spellBlockPerLevel());

        champion.setAttackRange(championResponse.stats().attackRange());

        champion.setHpRegen(championResponse.stats().hpRegen());
        champion.setHpRegenPerLevel(championResponse.stats().hpRegenPerLevel());

        champion.setMpRegen(championResponse.stats().mpRegen());
        champion.setMpRegenPerLevel(championResponse.stats().mpRegenPerLevel());

        champion.setCrit(championResponse.stats().crit());
        champion.setCritPerLevel(championResponse.stats().critPerLevel());

        champion.setAttackDamage(championResponse.stats().attackDamage());
        champion.setAttackDamagePerLevel(championResponse.stats().attackDamagePerLevel());

        champion.setAttackSpeedPerLevel(championResponse.stats().attackSpeedPerLevel());
        champion.setAttackSpeed(championResponse.stats().attackSpeed());

        champion.setDeleted(false);

        return champion;

    }

    public ChampionResponse toChampionResponse (Champion champion){

        ChampionStatsResponse statsResponse = new ChampionStatsResponse(
                champion.getHp(),
                champion.getHpPerLevel(),
                champion.getMp(),
                champion.getMpPerLevel(),
                champion.getMoveSpeed(),
                champion.getArmor(),
                champion.getArmorPerLevel(),
                champion.getSpellBlock(),
                champion.getSpellBlockPerLevel(),
                champion.getAttackRange(),
                champion.getHpRegen(),
                champion.getHpRegenPerLevel(),
                champion.getMpRegen(),
                champion.getMpRegenPerLevel(),
                champion.getCrit(),
                champion.getCritPerLevel(),
                champion.getAttackDamage(),
                champion.getAttackDamagePerLevel(),
                champion.getAttackSpeedPerLevel(),
                champion.getAttackSpeed()
        );


        return new ChampionResponse(champion.getName(), statsResponse);
    }

}
