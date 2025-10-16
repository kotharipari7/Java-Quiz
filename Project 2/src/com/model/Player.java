package com.model;

public class Player {
    private int playerId;
    private String playerName;
    private int score;

    // Constructors
    public Player() {}

    public Player(int playerId, String playerName, int score) {
        this.playerId = playerId;
        this.playerName = playerName;
        this.score = score;
    }
    public Player(String playerName) {
    	this.playerName=playerName;
    }

    // Getters and Setters
    public int getPlayerId() {
        return playerId;
    }

    public void setPlayerId(int playerId) {
        this.playerId = playerId;
    }

    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    // toString method for displaying player info
    @Override
    public String toString() {
        return "Player ID: " + playerId + ", Name: " + playerName + ", Score: " + score;
    }
}
