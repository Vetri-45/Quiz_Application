package com.vetri.quizapp.Controller;

import com.vetri.quizapp.Modal.QuestionWrapper;
import com.vetri.quizapp.Modal.Response;
import com.vetri.quizapp.Service.QuestionService;
import com.vetri.quizapp.Service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quiz")
public class QuizController {

    @Autowired
    QuizService quizService;

    @PostMapping("/create")
    public ResponseEntity<String> createQuiz(@RequestParam String category,@RequestParam int numQ,@RequestParam String title){
        return quizService.createQuiz(category,numQ,title);
    }

    @GetMapping("get/{id}")
    public ResponseEntity<List<QuestionWrapper>>getAllQuizQuestions(@PathVariable Integer id){

        return quizService.getQuizes(id);

    }

    @PostMapping("submit/{id}")

    public ResponseEntity<Integer> submitQuiz(@PathVariable Integer id, @RequestBody List<Response>responses){
        return quizService.submitquiz(id,responses);
    }






}
