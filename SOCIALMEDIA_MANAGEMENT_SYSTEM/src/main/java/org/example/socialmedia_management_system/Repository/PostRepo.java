package org.example.socialmedia_management_system.Repository;

import org.example.socialmedia_management_system.Entity.PostEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostRepo extends JpaRepository<PostEntity,Long> {
    public List<PostEntity> findByUserId(int userId);
}
