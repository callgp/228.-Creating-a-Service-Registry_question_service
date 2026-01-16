package com.gp.question_service.controller;


import com.gp.question_service.model.Question;
import com.gp.question_service.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

}
