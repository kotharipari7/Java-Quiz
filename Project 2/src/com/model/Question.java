package com.model;

public class Question {

    private int quesId;
    private String question;
    private String optionA;
    private String optionB;
    private String optionC;
    private String optionD;
    private String correctAns;

    // Constructors
    public Question() {}

    public Question(String question, String optionA, String optionB, String optionC, String optionD, String correctAns) {
        this.question = question;
        this.optionA = optionA;
        this.optionB = optionB;
        this.optionC = optionC;
        this.optionD = optionD;
        this.correctAns = correctAns;
    }

    public Question(int quesId, String question, String optionA, String optionB, String optionC, String optionD, String correctAns) {
        this.quesId = quesId;
        this.question = question;
        this.optionA = optionA;
        this.optionB = optionB;
        this.optionC = optionC;
        this.optionD = optionD;
        this.correctAns = correctAns;
    }

    // Getters and Setters
    public int getQuesId() {
        return quesId;
    }

    public void setQuesId(int quesId) {
        this.quesId = quesId;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getOptionA() {
        return optionA;
    }

    public void setOptionA(String optionA) {
        this.optionA = optionA;
    }

    public String getOptionB() {
        return optionB;
    }

    public void setOptionB(String optionB) {
        this.optionB = optionB;
    }

    public String getOptionC() {
        return optionC;
    }

    public void setOptionC(String optionC) {
        this.optionC = optionC;
    }

    public String getOptionD() {
        return optionD;
    }

    public void setOptionD(String optionD) {
        this.optionD = optionD;
    }

    public String getCorrectAns() {
        return correctAns;
    }

    public void setCorrectAns(String correctAns) {
        this.correctAns = correctAns;
    }

    // 🔹 Use in "View All Questions" (question with options only)
    public String toQuestionWithOptions() {
        return "\nQuestion ID: " + quesId +
               "\nQuestion: " + question +
               "\nA: " + optionA +
               "\nB: " + optionB +
               "\nC: " + optionC +
               "\nD: " + optionD;
    }

    // 🔹 Use in "View All Answers" (only ID + correct answer)
    public String toAnswerOnly() {
        return "Ques ID: " + quesId + " → Correct Answer: " + correctAns;
    }
}
