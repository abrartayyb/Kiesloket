package com.example.electionsbackend.service.serviceImplementation;

import com.example.electionsbackend.model.Post;
import com.example.electionsbackend.service.serviceInterface.IPostService;

import java.util.List;

public class PostServiceImpl implements IPostService {
    @Override
    public Post savePost(Post post) {
        return null;
    }

    @Override
    public List<Post> getAllPosts() {
        return List.of();
    }

    @Override
    public Post getPostById() {
        return null;
    }

    @Override
    public Post deletePostById() {
        return null;
    }

    @Override
    public Post updatePostById() {
        return null;
    }
}
