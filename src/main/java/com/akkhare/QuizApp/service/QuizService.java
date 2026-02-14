package com.akkhare.QuizApp.service;

import com.akkhare.QuizApp.dao.QuestionDao;
import com.akkhare.QuizApp.dao.QuizDao;
import com.akkhare.QuizApp.model.Question;
import com.akkhare.QuizApp.model.QuestionWrapper;
import com.akkhare.QuizApp.model.Quiz;
import com.akkhare.QuizApp.model.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuizService {

    @Autowired
     private QuestionDao questionDao;
    @Autowired
    private QuizDao quizDao;

    public ResponseEntity<?> createQuiz(int numQ) {
        List<Question> questions = questionDao.findRandomQuestions(numQ);

        Quiz quiz=new Quiz();
        quiz.setTitle("Java Quiz");
        quiz.setQuestions(questions);

        quizDao.save(quiz);
        return new ResponseEntity<>("Quiz Created", HttpStatus.CREATED);
    }

    public ResponseEntity<?> fetchQuiz(int id) {
        Quiz quiz = quizDao.findById(id).orElse(null);
        if(quiz==null)
            return new ResponseEntity<>("Quiz doesn't exist",HttpStatus.BAD_REQUEST);

        List<Question> questions = quiz.getQuestions();
        List<QuestionWrapper> userQuestions = new ArrayList<>();

        for(Question q:questions){
            QuestionWrapper question = new QuestionWrapper(
                q.getId(),q.getQuestion(),q.getOption1(),q.getOption2(),q.getOption3(),q.getOption4()
            );
            userQuestions.add(question);
        }
        return new ResponseEntity<>(userQuestions,HttpStatus.OK);
    }

    public ResponseEntity<?> calculateScore(int id, List<Response> responseList) {
        Quiz quiz= quizDao.findById(id).orElse(null);
        if(quiz==null)
            return new ResponseEntity<>("Quiz not found",HttpStatus.BAD_REQUEST);

        int score=0;
        for(Question q:quiz.getQuestions()){
            for(Response response:responseList){
                if(response.getId()==q.getId() && response.getAnswer().equals(q.getAnswer()))
                    score++;
            }
        }
        return new ResponseEntity<>("You have given "+score+" correct answers.",HttpStatus.OK);
    }
}
