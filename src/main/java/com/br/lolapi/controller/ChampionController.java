package com.br.lolapi.controller;

import com.br.lolapi.client.dto.ChampionResponse;
import com.br.lolapi.models.dto.ChampionStatsByLevelResponse;
import com.br.lolapi.service.ChampionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/champion")
public class ChampionController {

    @Autowired
    private ChampionService championService;

    @GetMapping(value = "/{champion}")
    public ResponseEntity<ChampionResponse> findChampion (@PathVariable String champion){

        ChampionResponse championResponse = championService.findChampion(champion);

        return ResponseEntity.ok(championResponse);
    }

    @GetMapping
    public ResponseEntity<List<ChampionResponse>> findAllChampions (){

        List<ChampionResponse> responses = championService.findAllChampions();

        return  ResponseEntity.ok(responses);

    }

    @GetMapping("/{name}/stats")
    public ResponseEntity<ChampionStatsByLevelResponse> findStatsByNameAndLevel(
            @PathVariable String name,
            @RequestParam Integer level
    ) {

        ChampionStatsByLevelResponse response = championService.findStatsByNameAndLevel(name, level);

        return ResponseEntity.ok(response);
    }


}
