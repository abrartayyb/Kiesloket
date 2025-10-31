package com.example.electionsbackend.service.serviceImplementation;

import com.example.electionsbackend.model.Post;
import com.example.electionsbackend.repository.PostRepository;
import com.example.electionsbackend.service.serviceInterface.IPostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.electionsbackend.dto.request.PostDto;

import java.util.List;

@Service
public class PostServiceImpl implements IPostService {

    @Autowired
    private PostRepository repo;
    @Override
    public boolean savePost(PostDto postDto) {
        if (!assignValues(postDto)){
            return false;
        }

        return true;
    }

    private boolean assignValues(PostDto postDto){
        try {
            Post post = new Post();
            post.setTitle(postDto.getTitle());
            post.setContent(postDto.getContent());
            post.setPublishedBy(postDto.getPublishedBy());

            repo.save(post);
            return true;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    /**
     * Retrieves all posts from the database
     * @return a list of posts
     */
    @Override
    public List<Post> getAllPosts() {
        return repo.findAll();
    }


    /**
     * Gets details of post based on the ID
     * @param postId
     * @return post details
     * @Author Michel Bos
     */
    @Override
    public PostDto getPostById(int postId) {
        PostDto postDto = new PostDto();
        Post post = repo.findById(postId).get();
        if(repo.findById(postId).isPresent()){
            postDto.setTitle(post.getTitle());
            postDto.setContent(post.getContent());
            postDto.setPublishedBy(post.getPublishedBy());
            postDto.setPublishedAt(post.getPublishingDate());
        } else return null;
        return postDto;
    }


}
