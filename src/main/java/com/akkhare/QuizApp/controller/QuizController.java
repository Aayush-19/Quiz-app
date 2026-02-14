package com.akkhare.QuizApp.controller;

import com.akkhare.QuizApp.model.Response;
import com.akkhare.QuizApp.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz/")
public class QuizController {
    @Autowired
    private QuizService service;

    @PostMapping("create")
    public ResponseEntity<?> createQuiz(@RequestParam int numQ){
        return service.createQuiz(numQ);
    }

    @GetMapping("fetch/{id}")
    public ResponseEntity<?> getAllQuiz(@PathVariable int id){
        return service.fetchQuiz(id);
    }

    @PostMapping("submit/{id}")
    public ResponseEntity<?> scoreQuiz(@PathVariable int id,@RequestBody List<Response> responseList){
        return service.calculateScore(id,responseList);
    }
}
