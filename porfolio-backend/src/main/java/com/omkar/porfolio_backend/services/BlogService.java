package com.omkar.porfolio_backend.services;
import com.omkar.porfolio_backend.Entity.*;
import com.omkar.porfolio_backend.Exceptions.BlogCanNotBeCreated;
import com.omkar.porfolio_backend.Exceptions.ResourceNotFoundException;
import com.omkar.porfolio_backend.Repository.BlogRepository;
//import com.omkar.porfolio_backend.Repository.ViewCountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
@Service
public class BlogService {
    @Autowired
    private BlogRepository blogRepository;
//    @Autowired
//    private ViewCountRepository viewCountRepository;



    public ResponseEntity<Blog> getBlog(Long id) {
        ResponseEntity responseEntity = new ResponseEntity<>(blogRepository.findById(id), HttpStatus.OK);
        return responseEntity;
    }

    public ResponseEntity<Blog> createBlog(CreateBlog createBlog) {

        if (
                createBlog.getTitle() == null ||
                        createBlog.getTitle().isBlank() ||
                        createBlog.getContent() == null ||
                        createBlog.getContent().isBlank()
        ) {
            throw new BlogCanNotBeCreated("Content or title is blank");
        }

        Blog blog = new Blog();
        blog.setTitle(createBlog.getTitle());

        // 🔥 FIX IS HERE
        blog.setContent(
                createBlog.getContent().replace("\\n", "\n")
        );

        blog.setCategory(createBlog.getCategory());
        blog.setStatus(BlogStatus.DRAFT);
        blog.setCreatedAt(LocalDateTime.now());

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(blogRepository.save(blog));
    }

    public ResponseEntity<Blog>publishBlog(Long id){

        Optional <Blog>blog=blogRepository.findById(id);
        blog.orElseThrow(()->new ResourceNotFoundException("Blog with ID:"+id+" is not found"));
        blog.get().setPublishedAt(LocalDateTime.now());
        blog.get().setStatus(BlogStatus.PUBLISHED);
        return ResponseEntity.status(HttpStatus.OK).body(blogRepository.save(blog.get()));

    }
    public ResponseEntity<List<Blog>> getBlogByDate(LocalDate date) {

        LocalDateTime start = date.atStartOfDay();
        LocalDateTime end = date.plusDays(1).atStartOfDay();

        List<Blog> blogs = blogRepository.getBlogByDate(
                BlogStatus.PUBLISHED,
                start,
                end
        );

        return ResponseEntity.ok(blogs);
    }
    public ResponseEntity<List<Blog>>getPublishBlogs(){
        return ResponseEntity.status(HttpStatus.OK).body(blogRepository.getPublishBlogs(BlogStatus.PUBLISHED));
    }
    public ResponseEntity<Blog>getBlogById(Long id){
        Optional<Blog>blog=blogRepository.findById(id);
        blog.orElseThrow(()->new ResourceNotFoundException("Resource with this id is not found"));
        if(blog.get().getPublishedAt()==null){
            return null;
        }
        return ResponseEntity.ok(blog.get());

    }
    public ResponseEntity<List<Blog>>getAllBlogs(){
        return ResponseEntity.ok(blogRepository.getAllBlogs());
    }
    public ResponseEntity<Blog>updateDraftBlog(Long id, String content, String title, Category category){
        Optional<Blog>blog=blogRepository.findById(id);
        blog.orElseThrow(()->new ResourceNotFoundException("Resource with this id is not found"));
        if(blog.get().getStatus().equals(BlogStatus.DRAFT)){
            blog.get().setTitle(title);
            blog.get().setContent(content);
            blog.get().setCategory(category);
            blogRepository.save(blog.get());
            return ResponseEntity.ok(blog.get());
        }
        return ResponseEntity.badRequest().build();

    }
    public ResponseEntity<Blog>deleteBlog(Long id){
        Optional<Blog>blog=blogRepository.findById(id);
        blog.orElseThrow(()->new ResourceNotFoundException("Blog with this id is not found"));
        blogRepository.deleteById(id);
        return ResponseEntity.accepted().body(blog.get());
    }
//    public ResponseEntity<Integer>countView(Long id,String ip){
//        Optional<Blog>blog=blogRepository.findById(id);
//        blog.orElseThrow(()->new ResourceNotFoundException("Resource with this id is not found"));
//        LocalDateTime oneHourAgo = LocalDateTime.now().minusHours(1);
//        int viewCount=viewCountRepository.countView(blog.get(),ip,oneHourAgo);
//        if(viewCount==0){
//            BlogViews blogViews=new BlogViews();
//            blogViews.setViewAt(LocalDateTime.now());
//            blogViews.setBlog(blog.get());
//            blogViews.setIpAddress(ip);
//            viewCountRepository.save(blogViews);
//            return ResponseEntity.ok(1);
//        }
//        return ResponseEntity.ok(viewCount);
//
//    }

}
