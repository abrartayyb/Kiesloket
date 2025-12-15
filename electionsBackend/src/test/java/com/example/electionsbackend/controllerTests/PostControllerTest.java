//package com.example.electionsbackend.controllerTests;
//
//import com.example.electionsbackend.controller.PostController;
//import com.example.electionsbackend.dto.request.PostDto;
//import com.example.electionsbackend.model.Post;
//import com.example.electionsbackend.repository.PostRepository;
//import com.example.electionsbackend.service.serviceImplementation.PostServiceImpl;
//import com.example.electionsbackend.service.serviceInterface.IPostService;
//import com.example.electionsbackend.util.AuthenticationUtils;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.DisplayName;
//import org.junit.jupiter.api.Nested;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;
//import org.springframework.http.ResponseEntity;
//
//import java.sql.Timestamp;
//import java.util.Arrays;
//import java.util.List;
//import java.util.Optional;
//
//import static org.junit.jupiter.api.Assertions.*;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.ArgumentMatchers.anyString;
//import static org.mockito.Mockito.*;
//@ExtendWith(MockitoExtension.class)
//class PostControllerTest {
//
//    @Mock
//    private PostRepository postRepository;
//
//    @Mock
//    private AuthenticationUtils authenticationUtils;
//
//
//    @Mock
//    private IPostService postServiceInterface;
//    private Post post;
//
//    @Mock
//    private PostServiceImpl postServiceImpl;  // mock the exact field used in controller
//
//    @InjectMocks
//    private PostController postController;
//
//    private PostDto validPostDto;
//
//    @BeforeEach
//    void setUp() {
//        validPostDto = new PostDto();
//        validPostDto.setTitle("Test Title");
//        validPostDto.setContent("Hello World");
//
//    }
//
//    @Nested
//    @DisplayName("Create post tests")
//    class CreatePostTests {
//
//        @Test
//        @DisplayName("Should create post successfully when authenticated")
//        void shouldCreatePostWhenAuthenticated() {
//            AuthenticationUtils.AuthenticationResult authResult = mock(AuthenticationUtils.AuthenticationResult.class);
//            when(authResult.isAuthenticated()).thenReturn(true);
//            when(authResult.getUsername()).thenReturn("MrTest");
//            when(authenticationUtils.authenticateUser(anyString())).thenReturn(authResult);
//
//            Post savedPost = new Post();
//            savedPost.setTitle(validPostDto.getTitle());
//            savedPost.setContent(validPostDto.getContent());
//            savedPost.setPublishedBy("MrTest");
//
//            when(postRepository.save(any(Post.class))).thenReturn(savedPost);
//
//            ResponseEntity<?> response = postController.create(validPostDto, "Bearer validToken");
//
//            assertEquals(201, response.getStatusCodeValue());
//            assertTrue(response.getBody() instanceof Post);
//            Post body = (Post) response.getBody();
//            assertEquals("Test Title", body.getTitle());
//            assertEquals("Hello World", body.getContent());
//            assertEquals("MrTest", body.getPublishedBy());
//
//            verify(postRepository, times(1)).save(any(Post.class));
//            verify(authenticationUtils, times(1)).authenticateUser("Bearer validToken");
//        }
//
//        @Test
//        @DisplayName("Should reject post creation when not authenticated")
//        void shouldRejectWhenNotAuthenticated() {
//            AuthenticationUtils.AuthenticationResult authResult = mock(AuthenticationUtils.AuthenticationResult.class);
//            when(authResult.isAuthenticated()).thenReturn(false);
//            doReturn(ResponseEntity.status(401).body("Unauthorized"))
//                    .when(authResult).getErrorResponse();
//            when(authenticationUtils.authenticateUser(anyString())).thenReturn(authResult);
//
//            ResponseEntity<?> response = postController.create(validPostDto, "Bearer invalidToken");
//
//            assertEquals(401, response.getStatusCodeValue());
//            assertEquals("Unauthorized", response.getBody());
//
//            verify(postRepository, never()).save(any(Post.class));
//            verify(authenticationUtils, times(1)).authenticateUser("Bearer invalidToken");
//        }
//    }
////    @Nested
////    @DisplayName("Get all post tests")
////    class GetAllPostTests {
////        @BeforeEach
////        void setUp() {
////            post = new Post();
////            post.setTitle("Test Title");
////            post.setContent("Hello World");
////            post.setPublishedBy("Mr test");
////            post.setPostId(1);
////            post.setPublishingDate(Timestamp.valueOf("2025-11-24 15:42:19"));
////
////            validPostDto = new PostDto();
////            validPostDto.setTitle("Test Title");
////            validPostDto.setContent("Hello World");
////            validPostDto.setPublishedBy("Mr test");
////            validPostDto.setPublishedAt(post.getPublishingDate());
////        }
////        @Test
////        @DisplayName("Should get all posts from controller")
////        void shouldGetAllPostsFromController() {
////            Post post = new Post();
////            post.setTitle("Test Title");
////
////            when(postServiceImpl.getAllPosts()).thenReturn(Arrays.asList(post));
////
////            List<Post> result = postController.getAllPosts();
////
////            assertFalse(result.isEmpty());
////            assertEquals(1, result.size());
////            assertEquals(post, result.get(0));
////
////            verify(postServiceImpl, times(1)).getAllPosts();
////        }
////    }
//    @Nested
//    @DisplayName("Get post by id test")
//    class GetPostByIdTests {
//        @BeforeEach
//        void setUp( ){
//            post = new Post();
//            post.setTitle("Test Title");
//            post.setContent("Hello World");
//            post.setPublishedBy("Mr test");
//            post.setPostId(1);
//            post.setPublishingDate(Timestamp.valueOf("2025-11-24 15:42:19"));
//
//            validPostDto = new PostDto();
//            validPostDto.setTitle("Test Title");
//            validPostDto.setContent("Hello World");
//            validPostDto.setPublishedBy("Mr test");
//            validPostDto.setPublishedAt(post.getPublishingDate());
//        }
//        @Test
//        @DisplayName("Should return post by id")
//        void shouldGetPostById() {
//            // Arrange
//            PostDto postDto = new PostDto();
//            postDto.setTitle("Test Title");
//            postDto.setContent("Test Content");
//
//            when(postServiceInterface.getPostById(1)).thenReturn(postDto);
//
//            // Act
//            ResponseEntity<PostDto> response = postController.showPostPage("1");
//
//            // Assert
//            assertEquals(200, response.getStatusCodeValue());
//            assertNotNull(response.getBody());
//            assertEquals("Test Title", response.getBody().getTitle());
//            assertEquals("Test Content", response.getBody().getContent());
//
//            verify(postServiceInterface, times(1)).getPostById(1);
//        }
//
////        @Test
////        @DisplayName("Should return 404 Not Found when post does not exist")
////        void shouldReturnNotFoundWhenIdDoesNotExist() {
////            // Arrange
////            when(postServiceInterface.getPostById(2)).thenReturn(null);
////
////            // Act
////            ResponseEntity<PostDto> response = postController.showPostPage("2");
////
////            // Assert
////            assertEquals(404, response.getStatusCodeValue());
////            assertNull(response.getBody());
////
////            verify(postServiceInterface, times(1)).getPostById(2);
////        }
//    }
//}
