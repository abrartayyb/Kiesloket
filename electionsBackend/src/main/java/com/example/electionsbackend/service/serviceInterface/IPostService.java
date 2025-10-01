package com.example.electionsbackend.service.serviceInterface;
import java.util.List;
import com.example.electionsbackend.model.Post;

public interface IPostService {
    public Post savePost(Post post);
    public List <Post> getAllPosts();
    public Post getPostById();
    public Post deletePostById();
    public Post updatePostById();
}
