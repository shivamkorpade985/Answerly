package com.example.QuoraAppClone.controllers;

import com.example.QuoraAppClone.dtos.CommentDTO;
import com.example.QuoraAppClone.models.Comment;
import com.example.QuoraAppClone.repositories.AnswerRepository;
import com.example.QuoraAppClone.repositories.CommentRepository;
import com.example.QuoraAppClone.repositories.UserRepository;
import com.example.QuoraAppClone.services.AnswerService;
import com.example.QuoraAppClone.services.CommentService;
import com.example.QuoraAppClone.services.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/comments")
@RequiredArgsConstructor
public class CommentController {

    private final CommentRepository commentRepository;
    private final CommentService commentService;
    private final AnswerService answerService;
//    private final AnswerService answerService;
//    private final UserService userService;

    @GetMapping("/answer/{answerId}")
    public List<Comment> getCommentByAnswerId(@PathVariable Long answerId,
                                             @RequestParam int page,
                                             @RequestParam int size){
        return commentService.getCommentsByAnswerId(answerId, page, size);
    } //Commented on answer

    @GetMapping("/{id}")
    public ResponseEntity<Comment> getCommentById(@PathVariable Long id){
        Optional<Comment> comment = commentService.getCommentById(id);
        return comment.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.noContent().build());
    }

    @GetMapping("/comment/{commentId}")
    public List<Comment> getCommentByCommentId(@PathVariable Long commentId,
                                                         @RequestParam int page,
                                                         @RequestParam int size){
        return commentService.getRepliesByCommentId(commentId,page,size);
    } //Commented on existing comment

    @PostMapping("/create")
    public Comment createComment(@RequestBody CommentDTO commentDTO){
        return commentService.createComment(commentDTO);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteCommentById(@PathVariable Long id){
        commentService.deleteCommentById(id);
        return ResponseEntity.noContent().build();
    }


}
