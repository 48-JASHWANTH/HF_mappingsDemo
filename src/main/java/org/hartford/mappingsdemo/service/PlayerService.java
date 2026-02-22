package org.hartford.mappingsdemo.service;

import org.hartford.mappingsdemo.model.Player;
import org.hartford.mappingsdemo.model.Team;
import org.hartford.mappingsdemo.repository.PlayerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlayerService {
    @Autowired
    PlayerRepository playerRepo;

    public List<Player> findAll(){
        return playerRepo.findAll();
    }

    public Player findById(Long id){
        return playerRepo.findById(id).orElse(null);
    }

    public Player addPlayer(Player player, Team team){
        player.setTeam(team);
        return playerRepo.save(player);
    }

    public Team findTeamByPlayer(Long id){
        Player p = playerRepo.findById(id).orElse(null);
        if(p == null) return null;
        return p.getTeam();
    }
}
