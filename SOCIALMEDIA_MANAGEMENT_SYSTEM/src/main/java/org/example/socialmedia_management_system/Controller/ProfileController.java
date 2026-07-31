package org.example.socialmedia_management_system.Controller;

import org.example.socialmedia_management_system.Entity.ProfileEntity;
import org.example.socialmedia_management_system.Service.ProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins="http://localhost:5173")

public class ProfileController {

    @Autowired
    private ProfileService ser;

    @PostMapping("/saveprofile")
    public ProfileEntity saveProfile(@RequestBody ProfileEntity en)
    {
        return ser.saveProfile(en);
    }

    @GetMapping("/getProfile/{userId}")
    public ProfileEntity getProfile(@PathVariable int userId)
    {
        return ser.getProfile(userId);
    }

    @PutMapping("/resetPassword")
    public String resetPassword(@RequestBody ProfileEntity en)
    {
        return ser.resetPassword(en);
    }

    @PatchMapping("/patch")
    public String patchPass(@RequestParam String email,@RequestParam String password)
    {
        return ser.changePass(email,password);
    }

}
