package com.example.electionsbackend.serviceTests;

import com.example.electionsbackend.dto.request.PostDto;
import com.example.electionsbackend.model.Post;
import com.example.electionsbackend.repository.PostRepository;
import com.example.electionsbackend.service.serviceImplementation.PostServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.Timestamp;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PostServiceImplTest {

    @Mock
    private PostRepository postRepository;

    @InjectMocks
    private PostServiceImpl postService;

    private Post post;
    private PostDto validPost;

    @Nested
    @DisplayName("Save post tests")
    class SavingPostTest {

        @BeforeEach
        void setUp() {
            post = new Post();
            post.setTitle("Test Title");
            post.setContent("Hello World");
            post.setPublishedBy("Mr test");
            post.setPostId(1);
            post.setPublishingDate(Timestamp.valueOf("2025-11-24 15:42:19"));

            validPost = new PostDto();
            validPost.setTitle("Test Title");
            validPost.setContent("Hello World");
            validPost.setPublishedBy("Mr test");
            validPost.setPublishedAt(post.getPublishingDate());
        }

        @Test
        @DisplayName("Should save post")
        void shouldSavePost() {
            when(postRepository.save(any(Post.class))).thenReturn(post);

            boolean result = postService.savePost(validPost);

            assertTrue(result);
            verify(postRepository, times(1)).save(any(Post.class));
        }

        @Test
        @DisplayName("Should reject empty post")
        void shouldRejectEmptyPost() {
            boolean result = postService.savePost(new PostDto());

            assertFalse(result);
            verify(postRepository, never()).save(any(Post.class));
        }

        @Nested
        @DisplayName("Get all posts tests")
        class GetAllPostsTests {
            @BeforeEach
            void setUp() {
                post = new Post();
                post.setTitle("Test Title");
                post.setContent("Hello World");
                post.setPublishedBy("Mr test");
                post.setPostId(1);
                post.setPublishingDate(Timestamp.valueOf("2025-11-24 15:42:19"));

                validPost = new PostDto();
                validPost.setTitle("Test Title");
                validPost.setContent("Hello World");
                validPost.setPublishedBy("Mr test");
                validPost.setPublishedAt(post.getPublishingDate());
            }

            @Test
            @DisplayName("Should get all posts")

            void shouldGetAllPosts() {
                when(postRepository.findAll()).thenReturn(Arrays.asList(post));

                List<Post> result = postService.getAllPosts();

                assertFalse(result.isEmpty());
                assertEquals(1, result.size());
                assertEquals(post, result.get(0));

                verify(postRepository, times(1)).findAll();
            }
            @Test
            @DisplayName("Should get no posts")
            void shouldGetNoPosts() {
                when(postRepository.findAll()).thenReturn(Collections.emptyList());

                List<Post> result = postService.getAllPosts();

                assertTrue(result.isEmpty());
                verify(postRepository, times(1)).findAll();
            }

        }

        @Nested
        @DisplayName("Get all posts tests")
        class GetPostByIdTests {
            @BeforeEach
            void setUp() {
                post = new Post();
                post.setTitle("Test Title");
                post.setContent("Hello World");
                post.setPublishedBy("Mr test");
                post.setPostId(1);
                post.setPublishingDate(Timestamp.valueOf("2025-11-24 15:42:19"));

                validPost = new PostDto();
                validPost.setTitle("Test Title");
                validPost.setContent("Hello World");
                validPost.setPublishedBy("Mr test");
                validPost.setPublishedAt(post.getPublishingDate());
            }
            @Test
            @DisplayName("Should get post by id")
            void shouldGetPostById() {
                when(postRepository.findById(1)).thenReturn(Optional.of(post));

                PostDto result = postService.getPostById(1);

                assertNotNull(result);
                verify(postRepository, times(1)).findById(1);
            }

            @Test
            @DisplayName("Should get null with no id")
            void shouldGetNullWithNoId() {
                when(postRepository.findById(0)).thenReturn(Optional.empty());

                PostDto result = postService.getPostById(0);

                assertNull(result);
                verify(postRepository, times(1)).findById(0);
            }
        }
    }

}
