package com.gp.question_service.controller;


import com.gp.question_service.model.Question;
import com.gp.question_service.model.QuestionWrapper;
import com.gp.question_service.model.Response;
import com.gp.question_service.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("question")
public class QuestionController {

    @Autowired
    QuestionService questionService;
    @GetMapping("allQuestions")
    public ResponseEntity<List<Question>> getAllQuestions(){
         return questionService.getAllQuestions();
    }

    @GetMapping("category/{category}")
    public ResponseEntity<List<Question>> getQuestionBYCategory(@PathVariable String category){
      // return questionService.getQuestionBYCategory(category);
        return questionService.getQuestionBYCategory(category);
   }

    @PostMapping("add")
    public ResponseEntity<String> addQuestion(@RequestBody Question question){
      //  return questionService.addQuestion(question);
        return questionService.addQuestion(question);
       // return "success";
    }
    @PutMapping("{id}")
    public ResponseEntity<Question> updateQuestion(@PathVariable Integer id, @RequestBody Question updatedQuestion) {
        return questionService.updateQuestion(id, updatedQuestion);
    }

    @DeleteMapping("/{id}")
    public String deleteQuestion(@PathVariable Integer id) {
        questionService.deleteQuestion(id);
        return "Question deleted successfully";
    }
    //generate
    //get questions (question id)
    //get score

@GetMapping("generate")
    public ResponseEntity<List<Integer>> getQuestionForQuiz(@RequestParam String categoryName, @RequestParam Integer numQuestions){
        // 1. Fetch questions from DB
      //  List<Question> questions= questionDao.findRandomQuestionsByCategory(categoryName,numQuestions);
 return questionService.getQuestionForQuiz(categoryName, numQuestions);
    }

@PostMapping("getQuestions")
    public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(@RequestBody List<Integer> questionIds){

        return questionService.getQuestionsFromId(questionIds);
    }

@PostMapping("getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<Response> responses){
        return questionService.getScore(responses);

}
}
