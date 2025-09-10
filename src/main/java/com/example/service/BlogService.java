package com.example.service;

import com.example.dto.BlogDto;
import com.example.entity.BlogEntity;
import com.example.exception.BlogNotFoundException;
import com.example.repository.BlogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BlogService {
    @Autowired
    private BlogRepository blogRepository;

    public List<BlogDto> getAllBlogs() {
        return blogRepository.findAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public BlogDto getBlogById(Long id) {
        BlogEntity blog = blogRepository.findById(id)
                .orElseThrow(() -> new BlogNotFoundException("Blog not found with id " + id));
        return toDto(blog);
    }

    public BlogDto createBlog(BlogDto blogDto) {
        BlogEntity blog = new BlogEntity();
        blog.setTitle(blogDto.getTitle());
        blog.setContent(blogDto.getContent());
        blog.setAuthor(blogDto.getAuthor());
        blog.setCreatedAt(LocalDateTime.now());
        blog.setUpdatedAt(null);

        BlogEntity saved = blogRepository.save(blog);
        return toDto(saved);
    }

    public BlogDto updateBlog(Long id, BlogDto blogDto) {
        BlogEntity blog = blogRepository.findById(id)
                .orElseThrow(() -> new BlogNotFoundException("Blog not found with id " + id));
        blog.setTitle(blogDto.getTitle());
        blog.setContent(blogDto.getContent());
        blog.setAuthor(blogDto.getAuthor());
        blog.setUpdatedAt(LocalDateTime.now());

        BlogEntity updated = blogRepository.save(blog);
        return toDto(updated);
    }

    public void deleteBlog(Long id) {
        if (!blogRepository.existsById(id)) {
            throw new BlogNotFoundException("Blog not found with id " + id);
        }
        blogRepository.deleteById(id);
    }

    private BlogDto toDto(BlogEntity blog) {
        return new BlogDto(
                blog.getId(),
                blog.getTitle(),
                blog.getContent(),
                blog.getAuthor(),
                blog.getCreatedAt()
        );
    }
}
