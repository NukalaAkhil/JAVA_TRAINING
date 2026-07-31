package org.example.socialmedia_management_system.Controller;

import org.example.socialmedia_management_system.Entity.PostEntity;
import org.example.socialmedia_management_system.Service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins="http://localhost:5173")
public class PostController {

    @Autowired
    private PostService ser;

    @PostMapping("/addpost")
    public PostEntity savePost(@RequestBody PostEntity post)
    {
        return ser.savePost(post);
    }
    @GetMapping("/getAll")
    public List<PostEntity> getAllPosts()
    {
        return ser.getAllPosts();
    }

    @GetMapping("/getUserPost/{userId}")
    public List<PostEntity> getPost(@PathVariable int userId){
        return ser.getPost(userId);
    }

    @PutMapping("/editPost")
    public String editPost(@RequestBody PostEntity post)
    {
        return ser.updatePost(post);
    }
}
