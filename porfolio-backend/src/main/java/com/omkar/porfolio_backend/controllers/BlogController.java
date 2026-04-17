package com.omkar.porfolio_backend.controllers;

import com.omkar.porfolio_backend.Entity.*;
import com.omkar.porfolio_backend.Repository.UserRepository;
import com.omkar.porfolio_backend.services.BlogService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.*;


import java.util.List;
@CrossOrigin(origins = "http://localhost:5173")
@Component
@RestController
@RequiredArgsConstructor
@RequestMapping("api/admin")
public class BlogController {

    private final BlogService blogService;
    private final UserRepository userRepository;
    private  final PasswordEncoder encoder;

    @PostMapping("create")
    public ResponseEntity<Blog> createBlog(@RequestBody CreateBlog blog) {
        return blogService.createBlog(blog);
    }

    @GetMapping("publish/{id}")
    public ResponseEntity<Blog> publishBlog(@PathVariable Long id) {
        return blogService.publishBlog(id);
    }

    @GetMapping("/getPublishBlogs")
    public ResponseEntity<List<Blog>>getPublishBlogs(){
        return blogService.getPublishBlogs();
    }

    @PutMapping("/updateBlog/{id}")
    public ResponseEntity<Blog>updateBlog(@PathVariable Long id,@RequestBody CreateBlog createBlog){
        return blogService.updateDraftBlog(id,createBlog.getContent(),createBlog.getTitle(),createBlog.getCategory());
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Blog> deleteBlog(@PathVariable Long id){
        return blogService.deleteBlog(id);
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@Valid @RequestBody LoginRequest request){
        User user=new User();
        user.setUsername(request.getUsername());
        user.setPassword(encoder.encode( request.getPassword()));
        user.setRole(Roles.Admin);
        userRepository.save(user);
        return ResponseEntity.ok("Successfully Created");

    }
    @GetMapping("/getAllBlog")
    public ResponseEntity<List<Blog>>getAllBlogs(){
        return blogService.getAllBlogs();

    }

}
