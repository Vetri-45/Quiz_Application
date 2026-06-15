package com.vetri.quizapp.Service;

import com.vetri.quizapp.Modal.Question;
import com.vetri.quizapp.Repository.QuestionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class QuestionService {
    @Autowired
    private QuestionRepo questionRepo;





    public List<Question>  getAllQuestions(){
        return questionRepo.findAll();
    }

    public List<Question> getQuestionsByCategory(String category) {
        return questionRepo.findByCategory(category);
    }


    public ResponseEntity<String> addQuestion(Question question) {
        try {
            questionRepo.save(question);
            return new ResponseEntity<>("Question added successfully", HttpStatus.CREATED);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>("Failed to add question", HttpStatus.BAD_REQUEST);
        }
    }

    public String updateById(Integer id, Question question) {
        Question exist = questionRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Question not found with id: " + id));

        if (question.getCategory() != null)
            exist.setCategory(question.getCategory());
        if (question.getQuestionTitle() != null)
            exist.setQuestionTitle(question.getQuestionTitle());
        if (question.getOption1() != null)
            exist.setOption1(question.getOption1());
        if (question.getOption2() != null)
            exist.setOption2(question.getOption2());
        if (question.getOption3() != null)
            exist.setOption3(question.getOption3());
        if (question.getOption4() != null)
            exist.setOption4(question.getOption4());
        if (question.getRightAnswer() != null)
            exist.setRightAnswer(question.getRightAnswer());
        if (question.getDificultylevel() != null)
            exist.setDificultylevel(question.getDificultylevel());

        questionRepo.save(exist);
        return "success";
    }
    public void  deleteAllQuestions() {
        questionRepo.deleteAll();

    }

    public void deleteById(Integer id) {
        questionRepo.deleteById(id);
    }
}
