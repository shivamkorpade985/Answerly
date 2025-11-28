package com.example.QuoraAppClone.controllers;

import com.example.QuoraAppClone.dtos.AnswerDTO;
import com.example.QuoraAppClone.models.Answer;
import com.example.QuoraAppClone.repositories.AnswerRepository;
import com.example.QuoraAppClone.repositories.UserRepository;
import com.example.QuoraAppClone.services.AnswerService;
import com.example.QuoraAppClone.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/answers")
@RequiredArgsConstructor
public class AnswerController {

    private final AnswerService answerService;

    @GetMapping("/{id}")
    public ResponseEntity<Answer> getAnswerById(Long id){
        Optional<Answer> answer = answerService.getAnswerById(id);
    return answer.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/question/{questionId}")
    public List<Answer> getAllAnswersByQuestionId(@PathVariable Long questionId,
                                                  @RequestParam int page,
                                                  @RequestParam int size){

        return answerService.getAnswersByQuestionId(questionId,page,size);
    }

    @PostMapping("/create")
    public Answer createAnswer(@RequestBody AnswerDTO answerDTO){
    return answerService.createAnswer(answerDTO);
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<Void> deleteAnswerById(@PathVariable Long id){
        answerService.deleteAnswerById(id);
        return ResponseEntity.noContent().build();
    }

}
