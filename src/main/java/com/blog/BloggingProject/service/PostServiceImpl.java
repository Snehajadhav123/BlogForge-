package com.blog.BloggingProject.service;

import com.blog.BloggingProject.dto.PostDTO;
import com.blog.BloggingProject.exception.PostNotFoundException;
import com.blog.BloggingProject.model.Post;
import com.blog.BloggingProject.repository.PostRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PostServiceImpl implements PostService {

    @Autowired
    private PostRepo postRepo;

    @Override
    public List<PostDTO> getAllPosts() {
        return postRepo.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public PostDTO getPostById(int id) {
        Post post = postRepo.findById(id)
                .orElseThrow(() -> new PostNotFoundException(id));
        return toDTO(post);
    }

    @Override
    public PostDTO createPost(PostDTO postDTO) {
        Post post = toEntity(postDTO);
        Post saved = postRepo.save(post);
        return toDTO(saved);
    }

    @Override
    public PostDTO updatePost(PostDTO postDTO) {
        // Verify the post exists before updating
        postRepo.findById(postDTO.getId())
                .orElseThrow(() -> new PostNotFoundException(postDTO.getId()));
        Post post = toEntity(postDTO);
        Post updated = postRepo.save(post);
        return toDTO(updated);
    }

    @Override
    public void deletePost(int id) {
        postRepo.findById(id)
                .orElseThrow(() -> new PostNotFoundException(id));
        postRepo.deleteById(id);
    }

    // --- Mapping helpers ---

    private PostDTO toDTO(Post post) {
        return new PostDTO(
                post.getId(),
                post.getTitle(),
                post.getAuthor(),
                post.getContent()
        );
    }

    private Post toEntity(PostDTO dto) {
        Post post = new Post();
        post.setId(dto.getId());
        post.setTitle(dto.getTitle());
        post.setAuthor(dto.getAuthor());
        post.setContent(dto.getContent());
        return post;
    }
}
