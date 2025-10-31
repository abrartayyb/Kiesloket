package com.example.electionsbackend.controller;

//import ch.qos.logback.core.model.Model;
import com.example.electionsbackend.dto.request.PostDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.example.electionsbackend.model.Post;
import com.example.electionsbackend.service.serviceInterface.IPostService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
* Creates a REST controller under /api.
* POST /api/createPost reads a PostDto, builds a Post, and saves it with PostRepository.
 * GET /api/GetAllPost returns a list of all the posts.
 * GET /api/{postId} returns all the contents of the posts.
* Returns the saved Post with HTTP 201 -> Created.
* @author: Abrar & Michel Bos
*/
@RestController
@RequestMapping ("/api")
@CrossOrigin(
        origins = "http://localhost:5174",
        allowedHeaders = "*",
        methods = {RequestMethod.GET, RequestMethod.POST}
)
public class PostController{

    private IPostService iPostService;

    public PostController(IPostService iPostService){
    this.iPostService = iPostService;
}


    @PostMapping("/createPost")
    public ResponseEntity<?> create(@RequestBody PostDto dto){
        boolean saved = iPostService.savePost(dto);
        if (!saved) {
            return ResponseEntity.badRequest().body("post not saved");
        }
        return ResponseEntity.status(HttpStatus.CREATED).body("Post saved!");
    }


    @GetMapping("/GetAllPost")
    public List<Post> getAllPosts() {
        return iPostService.getAllPosts();
    }

@GetMapping("/showPostPage/{postId}")
public ResponseEntity<PostDto> showPostPage(@PathVariable String postId) {
    PostDto post = iPostService.getPostById(Integer.parseInt(postId));
    if (post != null) {
        return ResponseEntity.ok(post);
    } else {
        return ResponseEntity.notFound().build();
    }
}

//@PostMapping("/save")
//    public Post savePost(
//            @ModelAttribute Post post,
//            Model model
//                         ){
//    service.savePost(post);
//    int id = service.savePost(post).getPostId();
//    String message = "Record with id : '"+id+"' is saved successfully !";
//    model.addAttribute("message", message);
//    return post;
//}

}
