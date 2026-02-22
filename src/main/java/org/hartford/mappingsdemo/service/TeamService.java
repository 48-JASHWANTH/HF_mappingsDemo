package org.hartford.mappingsdemo.service;

import org.hartford.mappingsdemo.model.Player;
import org.hartford.mappingsdemo.model.Team;
import org.hartford.mappingsdemo.repository.PlayerRepository;
import org.hartford.mappingsdemo.repository.TeamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeamService {
    @Autowired
    TeamRepository teamRepo;

    @Autowired
    PlayerRepository playerRepo;
    public List<Team> findAll(){
        return teamRepo.findAll();
    }

    public Team findById(Long id){
        return teamRepo.findById(id).orElse(null);
    }

    public Team addTeam(Team team){
        if(team.getPlayers() != null){
            team.getPlayers().forEach(player -> player.setTeam(team));
        }
        return teamRepo.save(team);
    }

    public List<Player> findPlayersByTeam(Long id){
        Team t = teamRepo.findById(id).orElse(null);
        if(t == null) return null;
        return t.getPlayers();
    }
}
