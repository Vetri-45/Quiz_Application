package com.vetri.quizapp.Service;

import com.vetri.quizapp.Modal.Question;
import com.vetri.quizapp.Modal.QuestionWrapper;
import com.vetri.quizapp.Modal.Quiz;
import com.vetri.quizapp.Modal.Response;
import com.vetri.quizapp.Repository.QuestionRepo;
import com.vetri.quizapp.Repository.QuizRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class QuizService {

    @Autowired
    QuizRepo quizRepo;

    @Autowired
    QuestionRepo questionRepo;
    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {
         List<Question> questions=questionRepo.findRandomQuestionByCategory(category,numQ);
        Quiz quiz=new Quiz();
        quiz.setTitle(title);
        quiz.setQuestion(questions);
        quizRepo.save(quiz);

        return new ResponseEntity<>("Success", HttpStatus.OK);
    }
    @Transactional
    public ResponseEntity<List<QuestionWrapper>> getQuizes(Integer id) {

        Optional<Quiz> quiz = quizRepo.findById(id);

        List<Question> fromDb= quiz.get().getQuestion();
        List<QuestionWrapper> user= new ArrayList<>();

        for(Question q :fromDb){

            QuestionWrapper qw=new QuestionWrapper(q.getId(),q.getQuestionTitle(),q.getOption1(),q.getOption2(),q.getOption3(),q.getOption4());

            user.add(qw);
        }

        return new ResponseEntity<>(user,HttpStatus.OK);







    }
    @Transactional
    public ResponseEntity<Integer> submitquiz(Integer id, List<Response> responses) {

        Quiz quiz =quizRepo.findById(id).get();

        List<Question>questions=quiz.getQuestion();
        Map<Integer,String>answerMap=new HashMap<>();
        for (Question q :questions) {
            answerMap.put(q.getId(), q.getRightAnswer());
        }
        int i=0;
        int right=0;
        for(Response response:responses){

            String correctAnswer =answerMap.get(response.getId());
            if (correctAnswer!=null&&correctAnswer.equals(response.getResponse())) {
                right++;
            }
        }

        return new ResponseEntity<>(right,HttpStatus.OK);
    }
}
