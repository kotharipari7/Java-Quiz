package com.service;

import java.sql.SQLException;
import java.util.List;
import com.dao.PlayerDao;
import com.model.Player;

public class PlayerService {

    PlayerDao dao = new PlayerDao();

    // 1. Add player
    public void addPlayer(Player player) throws SQLException {
        dao.addPlayer(player);
    }

    // 2. View player name with score
    public List<Player> getAllPlayers() throws SQLException {
        return dao.viewAllPlayers();
    }

    // 3. Delete player by name
    public void deletePlayerById(int id) throws SQLException {
        dao.deletePlayerById(id);
    }

    // 4. View player score by name
    public int getScoreByName(String name) throws SQLException {
        return dao.getScoreByPlayerName(name);
    }

    // 5. Update player name by id
    public void updatePlayerNameById(int id, String newName) throws SQLException {
        dao.updatePlayerNameById(id, newName);
    }

    // 6. Update score by player name
    public void updateScoreByName(String name, int newScore) throws SQLException {
        dao.updateScoreByPlayerName(name, newScore);
    }
    
    public void increaseScoreByPlayerId(int playerId) {
        try {
            dao.increaseScore(playerId); // DAO call
        } catch (SQLException e) {
            System.out.println("❌ Error updating score: " + e.getMessage());
        }
    }
    
    public Player getPlayerById(int pid) throws SQLException {
        return dao.getPlayerById(pid);
    }


}