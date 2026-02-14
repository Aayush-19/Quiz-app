package com.akkhare.QuizApp.service;

import com.akkhare.QuizApp.dao.QuestionDao;
import com.akkhare.QuizApp.model.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {
    @Autowired
    private QuestionDao questionDao;

    public List<Question> getAllQuestions() {
        return questionDao.findAll();
    }

    public ResponseEntity<?> addQuestionToQuiz(Question question) {
        try{
            questionDao.save(question);
        } catch (Exception e) {
            return new ResponseEntity<>(questionDao, HttpStatus.CREATED) ;
        }
        return new ResponseEntity<>("Unable to add Question",HttpStatus.BAD_REQUEST) ;
    }
}
