package com.example.BlogPosts.service;

import com.example.BlogPosts.dto.PostRequest;
import com.example.BlogPosts.entity.Post;
import com.example.BlogPosts.repository.PostRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;

@Service
public class PostService {

    private final PostRepository postRepository;

    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    public Post create(PostRequest req) {
        Post p = Post.builder()
                .title(req.getTitle())
                .content(req.getContent())
                .build();
        return postRepository.save(p);
    }

    public List<Post> getAll() {
        return postRepository.findAll();
    }

    public Post update(String id, PostRequest req) {
        Post p = postRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Post not found"));
        if (req.getTitle() != null && !req.getTitle().isBlank()) p.setTitle(req.getTitle());
        if (req.getContent() != null) p.setContent(req.getContent());
        return postRepository.save(p);
    }

    public void delete(String id) {
        Post p = postRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Post not found"));
        // Because of CascadeType.ALL & orphanRemoval, deleting post deletes comments in DB.
        postRepository.delete(p);
    }

    public Post getById(String id) {
        return postRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Post not found"));
    }
}
