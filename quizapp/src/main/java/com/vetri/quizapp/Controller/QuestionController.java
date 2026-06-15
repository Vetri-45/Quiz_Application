package com.vetri.quizapp.Controller;

import com.vetri.quizapp.Modal.Question;
import com.vetri.quizapp.Service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class QuestionController {

    @Autowired
    private QuestionService questionService;

    @GetMapping("/questions")
    public List<Question> getAllQuestions(){
        return questionService.getAllQuestions();

    }
    @GetMapping("/questions/{category}")
    public List<Question>  getQuestionsByCategory(@PathVariable String category){

        return questionService.getQuestionsByCategory(category);

    }
    @PostMapping("/questions")
    public ResponseEntity<String> addQuestion(@RequestBody Question question) {
        return questionService.addQuestion(question);
    }
    @PutMapping("/questions/{id}")
    public String updateById(@PathVariable Integer id,@RequestBody Question question){
        return questionService.updateById(id,question);

    }
    @DeleteMapping("/questions")
    public String deleteAllQuestions(){
        questionService.deleteAllQuestions();
        return "All questions Deleted";
    }

    @DeleteMapping("/questions/{id}")
    public String deleteById(@PathVariable Integer id){
        questionService.deleteById(id);
        return "successfully deleted: "+id ;
    }


}
