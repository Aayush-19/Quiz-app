package com.akkhare.QuizApp.dao;

import com.akkhare.QuizApp.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionDao extends JpaRepository<Question,Integer> {
    @Query(value = "select * from Question q order by random() limit :numQ ",nativeQuery = true)
    List<Question> findRandomQuestions(int numQ);
}
