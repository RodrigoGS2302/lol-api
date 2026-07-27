package com.br.lolapi.service;

import com.br.lolapi.client.DataDragonClient;
import com.br.lolapi.client.dto.ChampionResponse;
import com.br.lolapi.client.dto.DataDragonResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ChampionIntegrationService {

    @Autowired
    private DataDragonClient dataDragonClient;

    public ChampionResponse findChampion (String champion){

        DataDragonResponse dataDragonResponse = dataDragonClient.findChampion(champion);

        ChampionResponse championResponse = dataDragonResponse.data().get(champion);

        if (championResponse == null) {
            throw new RuntimeException(
                    "Campeão não encontrado: " + champion
            );
        }
        return championResponse;
    }

}
