package com.example.electionsbackend.service.serviceInterface;
import java.util.List;
import com.example.electionsbackend.model.Post;
import com.example.electionsbackend.dto.request.PostDto;


public interface IPostService {
    public boolean savePost(PostDto postDto);
    public List <Post> getAllPosts();
//    public Post getPostById(int id);
//    public Post deletePostById(int id);
//    public Post updatePostById(int id, Post post);


}
