package com.example.electionsbackend.service.serviceImplementation;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.electionsbackend.dto.request.PostDto;
import com.example.electionsbackend.model.Post;
import com.example.electionsbackend.repository.PostRepository;
import com.example.electionsbackend.service.serviceInterface.IPostService;

@Service
public class PostServiceImpl implements IPostService {

    @Autowired
    private PostRepository repo;

    @Override
    public boolean savePost(PostDto postDto) {
        try {
            if (postDto.getTitle() == null || postDto.getTitle().isBlank() ||
                    postDto.getContent() == null || postDto.getContent().isBlank() ||
                    postDto.getPublishedBy() == null || postDto.getPublishedBy().isBlank()) {
                return false;
            }
            Post post = new Post();
            post.setTitle(postDto.getTitle());
            post.setContent(postDto.getContent());
            post.setPublishedBy(postDto.getPublishedBy());

            Post savedPost = repo.save(post);

            return true;
        } catch (Exception e) {

            return false;
        }

    }


    /**
     * Gets all the post saved in the database
     * @return a list of all posts
     */
    @Override
    public List<Post> getAllPosts() {
        return repo.findAll();
    }

    /**
     * Gets details of post based on the ID
     *
     * @param postId
     * @return post details
     * @Author Michel Bos
     */
    @Override
    public PostDto getPostById(int postId) {
        Optional<Post> optionalPost = repo.findById(postId);
        if (optionalPost.isPresent()) {
            Post post = optionalPost.get();
            PostDto postDto = new PostDto();
            postDto.setTitle(post.getTitle());
            postDto.setContent(post.getContent());
            postDto.setPublishedBy(post.getPublishedBy());
            postDto.setPublishedAt(post.getPublishingDate());
            return postDto;
        } else {
            return null;
        }
    }
}
