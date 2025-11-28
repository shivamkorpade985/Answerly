package com.example.QuoraAppClone.repositories;

import com.example.QuoraAppClone.models.Tag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TagRepository extends JpaRepository<Tag,Long>{

    void deleteTagById(Long id);
}
