package com.service;

import java.sql.SQLException;
import java.util.List;
import com.dao.QuestionDao;
import com.model.Question;

public class QuestionService {
    
    QuestionDao dao = new QuestionDao();

    // 1. Add question
    public void addQuestion(Question q) throws SQLException {
        dao.addQuestion(q);
    }

    // 2. View all questions (without correct answer)
    public List<Question> viewAllQuestions() throws SQLException {
        return dao.viewAllQuestions();
    }

    // 3. Update full question text by ID
    public void updateQuestionText(int id, String question) throws SQLException {
        dao.updateQuestionText(id, question);
    }

    // 4. Delete question by ID
    public void deleteQuestion(int id) throws SQLException {
        dao.deleteQuestion(id);
    }

    // 5. Update option A by ID
    public void updateOptionA(int id, String optionA) throws SQLException {
        dao.updateOptionA(id, optionA);
    }

    // 6. Update option B by ID
    public void updateOptionB(int id, String optionB) throws SQLException {
        dao.updateOptionB(id, optionB);
    }

    // 7. Update option C by ID
    public void updateOptionC(int id, String optionC) throws SQLException {
        dao.updateOptionC(id, optionC);
    }

    // 8. Update option D by ID
    public void updateOptionD(int id, String optionD) throws SQLException {
        dao.updateOptionD(id, optionD);
    }

    // 9. Update correct answer by ID
    public void updateCorrectAnswer(int id, String correctAns) throws SQLException {
        dao.updateCorrectAnswer(id, correctAns);
    }

    public List<Question> viewAllCorrectAnswers() throws SQLException {
        return dao.getAllCorrectAnswers(); // same as DAO
    }
    public Question getQuestionById(int qid) throws SQLException {
        return dao.getQuestionById(qid);
    }

}