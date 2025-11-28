package com.example.QuoraAppClone.services;

import com.example.QuoraAppClone.dtos.QuestionDTO;
import com.example.QuoraAppClone.models.Question;
import com.example.QuoraAppClone.models.Tag;
import com.example.QuoraAppClone.models.User;
import com.example.QuoraAppClone.repositories.AnswerRepository;
import com.example.QuoraAppClone.repositories.QuestionRepository;
import com.example.QuoraAppClone.repositories.TagRepository;
import com.example.QuoraAppClone.repositories.UserRepository;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Data
public class QuestionService {

    private final UserRepository userRepository;
    private final QuestionRepository questionRepository;
//    private final AnswerRepository answerRepository;
    private final TagRepository tagRepository;

    //Delete Question by id
    public void deleteQuestionById(Long id){
        questionRepository.deleteById(id);
    }

    public Optional<Question> getQuestionById(Long id){
        return questionRepository.findById(id);
    }
    //Here paging is applied
    public List<Question> getQuestions(int page,int size){
        return questionRepository.findAll(PageRequest.of(page,size)).getContent();
    }

    public Question createQuestion(QuestionDTO questionDTO){
        Question question = new Question();

        question.setTitle(questionDTO.getTitle());
        question.setContent(questionDTO.getContent());

        Optional<User> user = userRepository.findById(questionDTO.getUserId());
        user.ifPresent(question::setUser);
        Set<Tag> tags = questionDTO.getTagIds()
                .stream()
                .map(tagRepository::findById)
                .filter(Optional::isPresent)
                .map(Optional::get)
                .collect(Collectors.toSet());

        question.setTags(tags);
        return questionRepository.save(question);
    }

}
