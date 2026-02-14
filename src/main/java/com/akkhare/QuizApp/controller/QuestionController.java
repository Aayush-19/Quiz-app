package com.akkhare.QuizApp.controller;

import com.akkhare.QuizApp.model.Question;
import com.akkhare.QuizApp.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/question")
public class QuestionController {

    @Autowired
    private QuestionService service;

    @GetMapping("all-questions")
    public List<Question> getQuestions(){
       return service.getAllQuestions();
    }

    @PostMapping("addQuestion")
    public ResponseEntity<?> addNewQuestion(@RequestBody Question question){
        return service.addQuestionToQuiz(question);
    }
}
