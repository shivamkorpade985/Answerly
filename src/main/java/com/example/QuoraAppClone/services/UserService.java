package com.example.QuoraAppClone.services;

import com.example.QuoraAppClone.dtos.UserDTO;
import com.example.QuoraAppClone.models.Tag;
import com.example.QuoraAppClone.models.User;
import com.example.QuoraAppClone.repositories.TagRepository;
import com.example.QuoraAppClone.repositories.UserRepository;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Data
public class UserService {

    private final UserRepository userRepository;
    private final TagRepository tagRepository;


    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    public Optional<User> getUserById(Long id){
        return userRepository.findById(id);
    }

    public User createUser(UserDTO userDTO){
        User user = new User();
        user.setUsername(userDTO.getUsername());
        user.setPassword(userDTO.getPassword());
        return userRepository.save(user);
    }

    public void deleteUser(Long id){
        userRepository.deleteById(id);
    }

    public String followTag(Long userId,Long tagId){
        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not Found"));
        Tag tag = tagRepository.findById(tagId).orElseThrow(() -> new RuntimeException("Tag is not found"));

        user.getFollowedTags().add(tag);
        userRepository.save(user);
        return "Tag Followed succesfully";
    }
}
