package com.gp.question_service.service;


import com.gp.question_service.dao.QuestionDao;
import com.gp.question_service.model.Question;
import com.gp.question_service.model.QuestionWrapper;
import com.gp.question_service.model.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService {

    @Autowired
    QuestionDao questionDao;
    public ResponseEntity<List<Question>> getAllQuestions() {
        try {
            return new ResponseEntity<>(questionDao.findAll(), HttpStatus.OK);
        } catch(Exception e){
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Question>> getQuestionBYCategory(String category) {
       // return questionDao.findByCategory(category);
        try {
            return new ResponseEntity<>(questionDao.findByCategory(category), HttpStatus.OK);
    } catch(Exception e){
        e.printStackTrace();
    }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<String> addQuestion(Question question) {
        try {
            questionDao.save(question);
       // return new ResponseEntity<>(questionDao.save(question), HttpStatus.OK);
        //try {
        return new ResponseEntity<>( "success",HttpStatus.CREATED);
    } catch(Exception e){
        e.printStackTrace();
    }
        return new ResponseEntity<>("Failed to add question", HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<Question> updateQuestion(Integer id, Question updatedQuestion) {
        try {
            Question existing = questionDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Question not found"));
        existing.setCategory(updatedQuestion.getCategory());
        existing.setDifficultylevel(updatedQuestion.getDifficultylevel());
        existing.setOption1(updatedQuestion.getOption1());
        existing.setOption2(updatedQuestion.getOption2());
        existing.setOption3(updatedQuestion.getOption3());
        existing.setOption4(updatedQuestion.getOption4());
        existing.setQuestionTitle(updatedQuestion.getQuestionTitle());
        existing.setRightAnswer(updatedQuestion.getRightAnswer());
        //return questionDao.save(existing);
        return new ResponseEntity<>(questionDao.save(existing),HttpStatus.OK);
    } catch(Exception e){
        e.printStackTrace();
    }
        //return new ResponseEntity<Question>(null, HttpStatus.BAD_REQUEST);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
    }

    public ResponseEntity<String> deleteQuestion(Integer id) {
        try {
            questionDao.deleteById(id);
            return new ResponseEntity<>("Question deleted successfully", HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>("Failed to delete question", HttpStatus.BAD_REQUEST);
    }

    public ResponseEntity<List<Integer>> getQuestionForQuiz(String categoryName, Integer numQuestions) {
        List<Integer> questions= questionDao.findRandomQuestionsByCategory(categoryName,numQuestions);
        //questionDao.findRandomQuestionsByCategory(categoryName,numQuestions);
        return new ResponseEntity<>(questions, HttpStatus.OK);
    }

    public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(List<Integer> questionIds){
        List<QuestionWrapper> wrappers= new ArrayList<>();

        List<Question> questions=new ArrayList<>();

        for (Integer id:questionIds){
            questions.add(questionDao.findById(id).get());
        }

        for (Question question :questions){
            QuestionWrapper wrapper= new QuestionWrapper();
            wrapper.setId(question.getId());
            wrapper.setQuestionTitle(question.getQuestionTitle());
            wrapper.setOption1(question.getOption1());
            wrapper.setOption2(question.getOption2());
            wrapper.setOption3(question.getOption3());
            wrapper.setOption4(question.getOption4());
            wrappers.add(wrapper);

        }
        return new ResponseEntity<>(wrappers, HttpStatus.OK);

    }

    public ResponseEntity<Integer> getScore(List<Response> responses) {
        //Quiz quiz = quizDao.findById(id).get();
      //  List<Question> questions = quiz.getQuestions();
        int right = 0;


        for (Response response: responses) {
            Question question=questionDao.findById(response.getId()).get();
            if (response.getResponse().equals(question.getRightAnswer())) {
                right++;
            }
        }

        return new ResponseEntity<>(right, HttpStatus.OK);
    }

    }

