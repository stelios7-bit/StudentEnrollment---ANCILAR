package com.example.BlogPosts.service;

import com.example.BlogPosts.dto.CommentRequest;
import com.example.blog.entity.Comment;
import com.example.BlogPosts.entity.Post;
import com.example.BlogPosts.repository.CommentRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;

@Service
public class CommentService {

    private final CommentRepository commentRepository;
    private final PostService postService;

    public CommentService(CommentRepository commentRepository, PostService postService) {
        this.commentRepository = commentRepository;
        this.postService = postService;
    }

    public Comment addToPost(String postId, CommentRequest req) {
        com.example.BlogPosts.entity.Post post = postService.getById(postId);
        Comment c = Comment.builder()
                .author(req.getAuthor())
                .text(req.getText())
                .post(post)
                .build();
        // Can also use post.addComment(c) and save post, but saving comment is fine.
        return commentRepository.save(c);
    }

    public List<Comment> getCommentsForPost(String postId) {
        // If post doesn't exist, throw 404
        postService.getById(postId);
        return commentRepository.findAllByPostId(postId);
    }

    public void delete(String id) {
        Comment c = commentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Comment not found"));
        commentRepository.delete(c);
    }
}
