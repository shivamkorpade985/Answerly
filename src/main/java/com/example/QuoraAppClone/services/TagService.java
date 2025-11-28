package com.example.QuoraAppClone.services;

import com.example.QuoraAppClone.dtos.TagDTO;
import com.example.QuoraAppClone.models.Tag;
import com.example.QuoraAppClone.repositories.QuestionRepository;
import com.example.QuoraAppClone.repositories.TagRepository;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Data
@RequiredArgsConstructor
public class TagService {


    private final QuestionRepository questionRepository;
    private final TagRepository tagRepository;

    public List<Tag> getAllTags(){
        return tagRepository.findAll();
    }

    public Tag createTag(TagDTO tagDTO){
        Tag tag = new Tag();

        tag.setName(tagDTO.getName());
        return tagRepository.save(tag);
    }

    //get tags by id
    public Optional<Tag> getTagById(Long id){

        return tagRepository.findById(id);
    }

    //delete tag
    public void deleteTagById(Long id){
        tagRepository.deleteById(id);
    }
}
