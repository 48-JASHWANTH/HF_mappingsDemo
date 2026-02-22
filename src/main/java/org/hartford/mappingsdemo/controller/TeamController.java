package org.hartford.mappingsdemo.controller;

import org.hartford.mappingsdemo.model.Player;
import org.hartford.mappingsdemo.model.Team;
import org.hartford.mappingsdemo.service.TeamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/teams")
public class TeamController {
    @Autowired
    TeamService ts;

    @PostMapping
    public Team addTeam(@RequestBody Team team){
        return ts.addTeam(team);
    }

    @GetMapping
    public List<Team> getAllTeam(){
        return ts.findAll();
    }

    @GetMapping("/{id}")
    public Team getById(@PathVariable Long id){
        return ts.findById(id);
    }

    @GetMapping("/player/{teamId}")
    public List<Player> findPlayersByTeam(@PathVariable Long teamId){
        return ts.findPlayersByTeam(teamId);
    }
}
