package com.model;

public class Response {
    private int responseId;
    private int playerId;
    private int quesId;
    private String answerGiven;

    // Constructors
    public Response() {}

    public Response(int playerId, int quesId, String answerGiven) {
        this.playerId = playerId;
        this.quesId = quesId;
        this.answerGiven = answerGiven;
    }

    public Response(int responseId, int playerId, int quesId, String answerGiven) {
        this.responseId = responseId;
        this.playerId = playerId;
        this.quesId = quesId;
        this.answerGiven = answerGiven;
    }

    // Getters and Setters
    public int getResponseId() {
        return responseId;
    }

    public void setResponseId(int responseId) {
        this.responseId = responseId;
    }

    public int getPlayerId() {
        return playerId;
    }

    public void setPlayerId(int playerId) {
        this.playerId = playerId;
    }

    public int getQuesId() {
        return quesId;
    }

    public void setQuesId(int quesId) {
        this.quesId = quesId;
    }

    public String getAnswerGiven() {
        return answerGiven;
    }

    public void setAnswerGiven(String answerGiven) {
        this.answerGiven = answerGiven;
    }

    // ToString
    @Override
    public String toString() {
        return "Response ID: " + responseId +
               ", Player ID: " + playerId +
               ", Question ID: " + quesId +
               ", Answer Given: " + answerGiven;
    }
}
