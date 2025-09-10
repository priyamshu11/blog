package com.example.controller;

import com.example.dto.BlogDto;
import com.example.entity.BlogEntity;
import com.example.exception.BlogNotFoundException;
import com.example.repository.BlogRepository;
import com.example.service.BlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/blogs")
public class BlogController {

    @Autowired
    private BlogRepository blogRepository;


    @Autowired
    private BlogService blogService;

    @GetMapping
    public List<BlogDto> getAllBlogs() {
        return blogService.getAllBlogs();
    }

    @GetMapping("/{id}")
    public BlogDto getBlogById(@PathVariable Long id) {
        return blogService.getBlogById(id);
    }

    @PostMapping
    public BlogDto createBlog(@RequestBody BlogDto blogDto) {
        return blogService.createBlog(blogDto);
    }

    @PutMapping("/{id}")
    public BlogDto updateBlog(@PathVariable Long id, @RequestBody BlogDto blogDto) {
        return blogService.updateBlog(id, blogDto);
    }

    @DeleteMapping("/{id}")
    public void deleteBlog(@PathVariable Long id) {
        blogService.deleteBlog(id);
    }
}
