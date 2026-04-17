package com.omkar.porfolio_backend.controllers;

import com.omkar.porfolio_backend.Entity.Blog;
import com.omkar.porfolio_backend.services.BlogService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
@RestController
@RequestMapping("/public/api")
public class PublicController {
    private final BlogService blogService;

    @GetMapping("/public")
    public String publicApi() {
        return "Public API - no auth needed";
    }

    @GetMapping("/secure")
    public String secureApi() {
        return "Secure API - authenticated user";
    }

    @GetMapping("publish/{id}")
    public ResponseEntity<Blog> publishBlog(@PathVariable Long id) {
        return blogService.publishBlog(id);
    }
    @GetMapping("/date/{date}")
    public ResponseEntity<List<Blog>> getBlogBydate(
            @PathVariable
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate date
    ) {
        return blogService.getBlogByDate(date);
    }
    @GetMapping("/getBlogById/{id}")
    public ResponseEntity<Blog>getBlogById(@PathVariable Long id){
        return blogService.getBlogById(id);

    }


    @GetMapping("/getPublishBlogs")
    public ResponseEntity<List<Blog>>getPublishBlogs(){
        return blogService.getPublishBlogs();
    }
}
