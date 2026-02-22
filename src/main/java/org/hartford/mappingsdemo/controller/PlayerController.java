package org.hartford.mappingsdemo.controller;

import org.hartford.mappingsdemo.model.Player;
import org.hartford.mappingsdemo.model.Team;
import org.hartford.mappingsdemo.service.PlayerService;
import org.hartford.mappingsdemo.service.TeamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/players")
public class PlayerController {
    @Autowired
    PlayerService ps;

    @Autowired
    TeamService ts;


    @PostMapping("/team/{teamId}")
    public Player addPlayer(@RequestBody Player player, @PathVariable Long teamId){
        Team team = ts.findById(teamId);
        return ps.addPlayer(player, team);
    }

    @GetMapping
    public List<Player> getAllPlayers(){
        return ps.findAll();
    }

    @GetMapping("/{id}")
    public Player getPlayerById(@PathVariable Long id){
        return ps.findById(id);
    }

    @GetMapping("/team/{playerId}")
    public Team findTeamByPlayer(@PathVariable Long playerId){
        return ps.findTeamByPlayer(playerId);
    }
}
