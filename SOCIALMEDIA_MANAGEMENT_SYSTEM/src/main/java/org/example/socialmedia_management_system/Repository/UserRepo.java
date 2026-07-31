package org.example.socialmedia_management_system.Repository;

import org.example.socialmedia_management_system.Entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<UserEntity,Long> {
    UserEntity findByEmail(String email);



}
