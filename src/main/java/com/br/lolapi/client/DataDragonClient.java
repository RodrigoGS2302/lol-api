package com.br.lolapi.client;

import com.br.lolapi.client.dto.ChampionResponse;
import com.br.lolapi.client.dto.DataDragonResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "dataDragonClient", url = "${clients.data-dragon.url}")
public interface DataDragonClient {

    @GetMapping("/cdn/16.14.1/data/pt_BR/champion/{champion}.json")
    public DataDragonResponse findChampion (@PathVariable String champion);
}
