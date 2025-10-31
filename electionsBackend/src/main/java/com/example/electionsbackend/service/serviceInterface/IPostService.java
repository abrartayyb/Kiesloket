package com.example.electionsbackend.service.serviceInterface;
import java.util.List;
import com.example.electionsbackend.model.Post;
import com.example.electionsbackend.dto.request.PostDto;


/**
 * Interface declaring abstract methods for the post service
 *
 * @Author Michel Bos
 */
public interface IPostService {
    public boolean savePost(PostDto postDto);
    public List <Post> getAllPosts();
    public PostDto getPostById(int postId);
}
