package com.example.QuoraAppClone.controllers;

import com.example.QuoraAppClone.dtos.TagDTO;
import com.example.QuoraAppClone.models.Tag;
import com.example.QuoraAppClone.services.TagService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/tags")
@RequiredArgsConstructor
public class TagController {
    private final TagService tagService;

    @GetMapping
    public List<Tag> getAllTags(){
        return tagService.getAllTags();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tag> getTagById(@PathVariable Long id){
        Optional<Tag> tag = tagService.getTagById(id);

        return tag.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/create")
    public Tag createTag(@RequestBody TagDTO tagDTO){
        return tagService.createTag(tagDTO);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteTag(@PathVariable Long id){
        tagService.deleteTagById(id);
        return ResponseEntity.noContent().build();
    }
}
