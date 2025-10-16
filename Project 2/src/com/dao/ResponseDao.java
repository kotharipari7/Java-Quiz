package com.dao;

import com.model.Response;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ResponseDao {
	private String URL="jdbc:mysql://localhost:3306/project";
	private String user="root";
	private String password="pari@12345";
	
	public Connection getConnection() throws SQLException{
		return DriverManager.getConnection(URL,user,password);
	}

    // 1. Insert Response
    public void insertResponse(Response r) throws SQLException {
        Connection con = getConnection();
        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO response (playerId, quesId, answerGiven) VALUES (?, ?, ?)"
        );
        ps.setInt(1, r.getPlayerId());
        ps.setInt(2, r.getQuesId());
        ps.setString(3, r.getAnswerGiven());

        int rows = ps.executeUpdate();
        if (rows > 0) {
            System.out.println("✅ Response inserted successfully.");
        }
    }

    // 2. Update Response
    public void updateResponse(int responseId, String newAnswer) throws SQLException {
        Connection con = getConnection();
        PreparedStatement ps = con.prepareStatement(
            "UPDATE response SET answerGiven = ? WHERE responseId = ?"
        );
        ps.setString(1, newAnswer);
        ps.setInt(2, responseId);

        int rows = ps.executeUpdate();
        if (rows > 0) {
            System.out.println("🔄 Response updated successfully.");
        }
    }

    // 3. View all responses (question, player ans, correct ans)
    public void viewAllResponsesWithDetails() throws SQLException {
        Connection con = getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(
            "SELECT r.responseId, p.playerName, q.question, r.answerGiven, q.correctAns " +
            "FROM response r " +
            "JOIN player p ON r.playerId = p.playerId " +
            "JOIN question q ON r.quesId = q.quesId"
        );

        while (rs.next()) {
            System.out.println("Response ID: " + rs.getInt(1));
            System.out.println("Player Name: " + rs.getString(2));
            System.out.println("Question: " + rs.getString(3));
            System.out.println("Answer Given: " + rs.getString(4));
            System.out.println("Correct Answer: " + rs.getString(5));
            System.out.println("------------------------------------------------");
        }
    }

    // 4. View responses by player name
    public void viewResponseByPlayerName(String name) throws SQLException {
        Connection con = getConnection();
        PreparedStatement ps = con.prepareStatement(
            "SELECT q.question, r.answerGiven, q.correctAns " +
            "FROM response r " +
            "JOIN player p ON r.playerId = p.playerId " +
            "JOIN question q ON r.quesId = q.quesId " +
            "WHERE p.playerName = ?"
        );
        ps.setString(1, name);
        ResultSet rs = ps.executeQuery();

        while (rs.next()) {
            System.out.println("Question: " + rs.getString(1));
            System.out.println("Answer Given: " + rs.getString(2));
            System.out.println("Correct Answer: " + rs.getString(3));
            System.out.println("------------------------------------------------");
        }
    }
    public void insertResponsee(Response r) throws SQLException {
        Connection con = getConnection();
        PreparedStatement ps = con.prepareStatement("INSERT INTO response(playerId, quesId, answerGiven) VALUES (?, ?, ?)");
        ps.setInt(1, r.getPlayerId());
        ps.setInt(2, r.getQuesId());
        ps.setString(3, r.getAnswerGiven());
        ps.executeUpdate();
    }

}
