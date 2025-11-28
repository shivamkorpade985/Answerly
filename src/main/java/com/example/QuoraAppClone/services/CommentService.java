package com.example.QuoraAppClone.services;

import com.example.QuoraAppClone.dtos.AnswerDTO;
import com.example.QuoraAppClone.dtos.CommentDTO;
import com.example.QuoraAppClone.models.Answer;
import com.example.QuoraAppClone.models.Comment;
import com.example.QuoraAppClone.repositories.AnswerRepository;
import com.example.QuoraAppClone.repositories.CommentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentRepository commentRepository;
    private final AnswerRepository answerRepository;


    public List<Comment> getCommentsByAnswerId(Long answerId, int page, int size){

         Page<Comment> result  = commentRepository.findByAnswerId(answerId,PageRequest.of(page,size));
    return  result.getContent(); //Here we are converting Page<T> to List<T> that we are expecting to return because be don't want meta data of that data
    }

    public List<Comment> getRepliesByCommentId(Long commentId,int page,int size){
        Page<Comment> result = commentRepository.findByParentCommentId(commentId,PageRequest.of(page,size));
    return result.getContent();
    }

    public Optional<Comment> getCommentById(Long id){
        return commentRepository.findById(id);
    }


    public Comment createComment(CommentDTO commentDTO){
        Comment comment = new Comment();
        comment.setContent(commentDTO.getContent());

        Optional<Answer> answer = answerRepository.findById(commentDTO.getAnswerId());
    answer.ifPresent(comment::setAnswer); //Used when mapping is in the model

        if(commentDTO.getParentCommentId() != null){
            Optional<Comment> parentComment = commentRepository.findById(commentDTO.getParentCommentId());

            parentComment.ifPresent(comment::setParentComment);
        }

        return commentRepository.save(comment);
    }

    public void deleteCommentById(Long id){
        commentRepository.deleteById(id);
    }
}
