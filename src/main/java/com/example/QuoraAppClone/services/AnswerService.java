package com.example.QuoraAppClone.services;

import com.example.QuoraAppClone.dtos.AnswerDTO;
import com.example.QuoraAppClone.dtos.CommentDTO;
import com.example.QuoraAppClone.models.Answer;
import com.example.QuoraAppClone.models.Comment;
import com.example.QuoraAppClone.models.Question;
import com.example.QuoraAppClone.models.User;
import com.example.QuoraAppClone.repositories.AnswerRepository;
import com.example.QuoraAppClone.repositories.CommentRepository;
import com.example.QuoraAppClone.repositories.QuestionRepository;
import com.example.QuoraAppClone.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AnswerService {

    private final AnswerRepository answerRepository;
    private final QuestionRepository questionRepository;
    private final UserRepository userRepository;


    public Optional<Answer> getAnswerById(Long id){
        return answerRepository.findById(id);

    }

    public List<Answer> getAnswersByQuestionId(Long questionId,int page,int size){
        Page<Answer> result =  answerRepository.findByQuestionId(questionId, PageRequest.of(page,size));
        return result.getContent();
    }


    public Answer createAnswer(AnswerDTO answerDTO){
        Answer answer = new Answer();

        answer.setContent(answerDTO.getContent());

        Optional<Question> question = questionRepository.findById(answerDTO.getQuestionId());
        question.ifPresent(answer::setQuestion);

        Optional<User> user = userRepository.findById(answerDTO.getUserId());
        user.ifPresent(answer::setUser);

        return answerRepository.save(answer);
    }

    public void deleteAnswerById(Long id){
        answerRepository.deleteById(id);
    }

}
