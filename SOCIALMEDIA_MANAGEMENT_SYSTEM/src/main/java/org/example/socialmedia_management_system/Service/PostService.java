package org.example.socialmedia_management_system.Service;

import org.example.socialmedia_management_system.Entity.PostEntity;
import org.example.socialmedia_management_system.Repository.PostRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.swing.text.html.parser.Entity;
import java.util.List;

@Service
public class PostService {
    @Autowired
    private PostRepo repo;
    public PostEntity savePost(PostEntity post)
    {

        return repo.save(post);
    }

    public List<PostEntity> getAllPosts()
    {
        return repo.findAll();
    }

    public List<PostEntity> getPost(int userId){
        return repo.findByUserId(userId);
    }

    public String updatePost(PostEntity post)
    {
        PostEntity existing=repo.findById(post.getId()).orElse(null);
        existing.setTitle(post.getTitle());
        existing.setDescription(post.getDescription());
        existing.setPostImage(post.getPostImage());
        repo.save(existing);
        return "Post successfully";
    }

    public String deletePost(PostEntity post)
    {
        repo.deleteById(post.getId());
        return "Post deleted Successfully!";
    }

    public String deleteJing(Long id)
    {
        repo.deleteById(id);
        return "Post deleted successfully";
    }

    public String deleteDan(PostEntity post)
    {
        repo.delete(post);
        return "All posts deleted successfully";
    }
}
