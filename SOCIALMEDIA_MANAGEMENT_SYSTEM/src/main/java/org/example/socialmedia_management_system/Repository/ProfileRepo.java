package org.example.socialmedia_management_system.Repository;

import org.example.socialmedia_management_system.Entity.ProfileEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfileRepo extends JpaRepository<ProfileEntity,Long> {

    public ProfileEntity findByUserId(int userId);
    public ProfileEntity findByEmail(String email);
}
