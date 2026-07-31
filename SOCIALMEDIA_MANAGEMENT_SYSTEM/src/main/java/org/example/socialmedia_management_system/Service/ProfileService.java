package org.example.socialmedia_management_system.Service;

import org.apache.logging.log4j.util.PropertyFilePropertySource;
import org.example.socialmedia_management_system.Entity.ProfileEntity;
import org.example.socialmedia_management_system.Entity.UserEntity;
import org.example.socialmedia_management_system.Repository.ProfileRepo;
import org.example.socialmedia_management_system.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProfileService {
    @Autowired
    private ProfileRepo repo;

    @Autowired
    private UserRepo uRepo;

    @Autowired
    private UserRepo userRepo;

    public ProfileEntity saveProfile(ProfileEntity en)
    {
        return repo.save(en);
    }

    public ProfileEntity getProfile(int userId)
    {
        return repo.findByUserId(userId);
    }

    public String resetPassword(ProfileEntity en)
    {
        UserEntity existing = userRepo.findByEmail(en.getEmail());

        if(existing==null)
        {
            return "user not found";
        }
        existing.setPassword(en.getPassword());
        existing.setConfirmPassword(en.getPassword());
        userRepo.save(existing);
        return "Updated Successfully!";
    }


    public String changePass(String email,String pass) {
        UserEntity existing = userRepo.findByEmail(email);
        if(existing==null)
        {
            return "user not found";
        }
        existing.setPassword(pass);
        existing.setConfirmPassword(pass);
        userRepo.save(existing);
        return "Updated Successfully!";

    }
}

