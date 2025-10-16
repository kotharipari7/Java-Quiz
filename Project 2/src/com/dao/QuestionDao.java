package com.dao;

import java.sql.*;
import java.util.*;

import com.model.Question;

public class QuestionDao {
	private String URL="jdbc:mysql://localhost:3306/project";
	private String user="root";
	private String password="pari@12345";
	
	public Connection getConnection() throws SQLException{
		return DriverManager.getConnection(URL,user,password);
	}


    // 1. Add question
    public void addQuestion(Question q) throws SQLException {
        String sql = "INSERT INTO question (question, optionA, optionB, optionC, optionD, correctAns) VALUES (?, ?, ?, ?, ?, ?)";
        Connection con=getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, q.getQuestion());
        ps.setString(2, q.getOptionA());
        ps.setString(3, q.getOptionB());
        ps.setString(4, q.getOptionC());
        ps.setString(5, q.getOptionD());
        ps.setString(6, q.getCorrectAns());
        ps.executeUpdate();
    }

    // 2. View all questions (without correct answer)
    public List<Question> viewAllQuestions() throws SQLException {
        List<Question> list = new ArrayList<>();
        String sql = "SELECT quesId, question, optionA, optionB, optionC, optionD FROM question";
        Connection con=getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);
        while (rs.next()) {
            Question q = new Question();
            q.setQuesId(rs.getInt("quesId"));
            q.setQuestion(rs.getString("question"));
            q.setOptionA(rs.getString("optionA"));
            q.setOptionB(rs.getString("optionB"));
            q.setOptionC(rs.getString("optionC"));
            q.setOptionD(rs.getString("optionD"));
            // Not setting correctAns
            list.add(q);
        }
        return list;
    }

    // 3. Update question text by ID
    public void updateQuestionText(int id, String newText) throws SQLException {
        String sql = "UPDATE question SET question=? WHERE quesId=?";
        Connection con=getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, newText);
        ps.setInt(2, id);
        ps.executeUpdate();
    }

    // 4. Delete question by ID
    public void deleteQuestion(int id) throws SQLException {
        String sql = "DELETE FROM question WHERE quesId=?";
        Connection con=getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
    }

    // 5. Update option A
    public void updateOptionA(int id, String newA) throws SQLException {
        String sql = "UPDATE question SET optionA=? WHERE quesId=?";
        Connection con=getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, newA);
        ps.setInt(2, id);
        ps.executeUpdate();
    }

    // 6. Update option B
    public void updateOptionB(int id, String newB) throws SQLException {
        String sql = "UPDATE question SET optionB=? WHERE quesId=?";
        Connection con=getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, newB);
        ps.setInt(2, id);
        ps.executeUpdate();
    }

    // 7. Update option C
    public void updateOptionC(int id, String newC) throws SQLException {
        String sql = "UPDATE question SET optionC=? WHERE quesId=?";
        Connection con=getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, newC);
        ps.setInt(2, id);
        ps.executeUpdate();
    }

    // 8. Update option D
    public void updateOptionD(int id, String newD) throws SQLException {
        String sql = "UPDATE question SET optionD=? WHERE quesId=?";
        Connection con=getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, newD);
        ps.setInt(2, id);
        ps.executeUpdate();
    }

    // 9. Update correct answer
    public void updateCorrectAnswer(int id, String newAns) throws SQLException {
        String sql = "UPDATE question SET correctAns=? WHERE quesId=?";
        Connection con=getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, newAns);
        ps.setInt(2, id);
        ps.executeUpdate();
    }

    // 10. View all correct answers (separately)
    public List<Question> getAllCorrectAnswers() throws SQLException {
        List<Question> list = new ArrayList<>();
        String sql = "SELECT quesId, correctAns FROM question";
        Connection con = getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);
        while (rs.next()) {
            Question q = new Question();
            q.setQuesId(rs.getInt("quesId"));
            q.setCorrectAns(rs.getString("correctAns"));
            list.add(q);
        }
        return list;
    }
        public Question getQuestionById(int id) throws SQLException {
            Connection con = getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM question WHERE quesId = ?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Question(
                    rs.getInt("quesId"),
                    rs.getString("question"),
                    rs.getString("optionA"),
                    rs.getString("optionB"),
                    rs.getString("optionC"),
                    rs.getString("optionD"),
                    rs.getString("correctAns")
                );
            }
            return null;
        

    }
}

