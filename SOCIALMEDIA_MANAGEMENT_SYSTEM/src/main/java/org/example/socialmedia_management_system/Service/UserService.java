package org.example.socialmedia_management_system.Service;

import org.apache.catalina.User;
import org.example.socialmedia_management_system.Entity.UserEntity;
import org.example.socialmedia_management_system.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepo repo;

    public String userSignUp(UserEntity user)
    {
        UserEntity existing=repo.findByEmail(user.getEmail());

        if(existing==null && user.getPassword().equals(user.getConfirmPassword())){
            repo.save(user);
            return "user sign up was successful";
        }
//        repo.save(user);
        return "user already exists";
    }


    public UserEntity userLogin(UserEntity user)
    {
        UserEntity existing = repo.findByEmail(user.getEmail());
        if (existing!=null && user.getPassword().equals(existing.getPassword()))
        {
            return existing;
        }
        return null;
    }

    public UserEntity updateProfile(UserEntity user)
    {
        UserEntity existing = repo.findByEmail(user.getEmail());
        existing.setPassword(user.getPassword());
        existing.setConfirmPassword(user.getPassword());
        return repo.save(existing);
    }
}
