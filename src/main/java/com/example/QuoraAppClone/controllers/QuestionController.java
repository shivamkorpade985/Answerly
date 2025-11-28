package com.example.QuoraAppClone.controllers;

import com.example.QuoraAppClone.dtos.QuestionDTO;
import com.example.QuoraAppClone.models.Question;
import com.example.QuoraAppClone.models.User;
import com.example.QuoraAppClone.services.QuestionService;
import com.example.QuoraAppClone.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/questions")
@RequiredArgsConstructor
public class QuestionController {
    private final QuestionService questionService;
    private final UserService userService;

    @GetMapping
    public List<Question> getAllQuestions(@RequestParam int page,
                                          @RequestParam int size){
        return questionService.getQuestions(page,size);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Question> getQuestionById(@PathVariable Long id){
            Optional<Question> question = questionService.getQuestionById(id);
        return question.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/create")
    public Question createQuestion(@RequestBody QuestionDTO questionDTO){
        return questionService.createQuestion(questionDTO);

    }

    @DeleteMapping("/delete/{id}")
    public void deleteQuestionById(@PathVariable Long id){
        questionService.deleteQuestionById(id);
    }
}
