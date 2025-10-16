package com.service;


import java.sql.SQLException;
import com.dao.ResponseDao;
import com.model.Response;

public class ResponseService {
    
    ResponseDao dao = new ResponseDao();
   
    // 1. Insert response
    public void insertResponse(Response r) {
        try {
            dao.insertResponse(r);
        } catch (SQLException e) {
            System.out.println("Error inserting response: " + e.getMessage());
        }
    }

    // 2. Update response
    public void updateResponse(int responseId, String newAnswer) {
        try {
            dao.updateResponse(responseId, newAnswer);
        } catch (SQLException e) {
            System.out.println("Error updating response: " + e.getMessage());
        }
    }

    // 3. View all responses with question, player ans and correct ans
    public void viewAllResponsesWithDetails() {
        try {
            dao.viewAllResponsesWithDetails();
        } catch (SQLException e) {
            System.out.println("Error displaying responses: " + e.getMessage());
        }
    }

    // 4. View responses by player name
    public void viewResponseByPlayerName(String name) {
        try {
            dao.viewResponseByPlayerName(name);
        } catch (SQLException e) {
            System.out.println("Error fetching response for player: " + e.getMessage());
        }
    }
        public void insertResponse(int playerId, int quesId, String answerGiven) {
            Response response = new Response();
            response.setPlayerId(playerId);
            response.setQuesId(quesId);
            response.setAnswerGiven(answerGiven);

            try {
                dao.insertResponse(response);  // Assuming responseDao already exists
            } catch (SQLException e) {
                System.out.println("❌ Error inserting response: " + e.getMessage());
            }
        

    }
    
    
}
