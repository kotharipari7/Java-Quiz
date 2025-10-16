package com.dao;

import com.model.Player;
import java.sql.*;
import java.util.*;

public class PlayerDao {

    private Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/project";
        String user = "root";
        String password = "pari@12345";
        return DriverManager.getConnection(url, user, password);
    }

    // 1. Add player
    public void addPlayer(Player player) throws SQLException {
        String sql = "INSERT INTO player(playerName, score) VALUES (?, ?)";
        Connection con = getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, player.getPlayerName());
        ps.setInt(2, player.getScore());
        ps.executeUpdate();
    }

    // 2. View all player name with score
    public List<Player> viewAllPlayers() throws SQLException {
        List<Player> list = new ArrayList<>();
        String sql = "SELECT * FROM player";
        Connection con = getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);
        while (rs.next()) {
            Player p = new Player();
            p.setPlayerId(rs.getInt("playerId"));
            p.setPlayerName(rs.getString("playerName"));
            p.setScore(rs.getInt("score"));
            list.add(p);
        }
        return list;
    }

    // 3. Delete player by ID
    public void deletePlayerById(int id) throws SQLException {
        String sql = "DELETE FROM player WHERE playerId = ?";
        Connection con = getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
    }

    // 4. View player score by name
    public int getScoreByPlayerName(String name) throws SQLException {
        String sql = "SELECT score FROM player WHERE playerName = ?";
        Connection con = getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, name);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return rs.getInt("score");
        }
        return -1; // Not found
    }

    // 5. Update player name by ID
    public void updatePlayerNameById(int id, String newName) throws SQLException {
        String sql = "UPDATE player SET playerName = ? WHERE playerId = ?";
        Connection con = getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, newName);
        ps.setInt(2, id);
        ps.executeUpdate();
    }

    // 6. Update score by player name
    public void updateScoreByPlayerName(String name, int newScore) throws SQLException {
        String sql = "UPDATE player SET score = ? WHERE playerName = ?";
        Connection con = getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, newScore);
        ps.setString(2, name);
        ps.executeUpdate();
    }
    public void increaseScore(int playerId) throws SQLException {
        Connection con = getConnection();
        PreparedStatement ps = con.prepareStatement("UPDATE player SET score = score + 1 WHERE playerId = ?");
        ps.setInt(1, playerId);
        ps.executeUpdate();
    }

    public Player getPlayerById(int pid) throws SQLException {
        Connection con = getConnection();
        PreparedStatement ps = con.prepareStatement("SELECT * FROM player WHERE playerId = ?");
        ps.setInt(1, pid);
        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            Player player = new Player();
            player.setPlayerId(rs.getInt("playerId"));
            player.setPlayerName(rs.getString("playerName"));
            player.setScore(rs.getInt("score"));
            return player;
        }
        return null;
    }

}