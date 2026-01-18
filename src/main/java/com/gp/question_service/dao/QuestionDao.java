package com.gp.question_service.dao;


import com.gp.question_service.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionDao extends JpaRepository<Question, Integer> {
    List<Question> findByCategory(String category);


   // @Query(value="SELECT * FROM question q where q.category=:category ORDER BY RANDOM() LIMIT :numQ",nativeQuery = true)
   @Query(value="SELECT q.id FROM question q WHERE LOWER(q.category) = LOWER(:category) ORDER BY RANDOM() LIMIT :numQ", nativeQuery = true)
  // List<Question> findRandomQuestionsByCategory(@Param("category") String category, @Param("numQ") int numQ);
    //List<Integer> findRandomQuestionsByCategory(@Param("category") String category, @Param("numQ")  int numQ);
   List<Integer> findRandomQuestionsByCategory(String category,  int numQ);
//    public void getAllQuestions() {
//    }
}
