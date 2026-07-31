package org.example.socialmedia_management_system.Controller;


import org.example.socialmedia_management_system.Entity.UserEntity;
import org.example.socialmedia_management_system.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins="http://localhost:5173")
public class UserController {

    @Autowired
    private UserService ser;

    @PostMapping("/register")
    public String userSignup(@RequestBody UserEntity user)
    {
        return ser.userSignUp(user);
    }
    @PostMapping("/login")
    public UserEntity userLogin(@RequestBody UserEntity user)
    {
        return ser.userLogin(user);
    }
}
