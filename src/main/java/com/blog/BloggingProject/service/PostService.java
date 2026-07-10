package com.blog.BloggingProject.service;

import com.blog.BloggingProject.dto.PostDTO;

import java.util.List;

public interface PostService {

    List<PostDTO> getAllPosts();

    PostDTO getPostById(int id);

    PostDTO createPost(PostDTO postDTO);

    PostDTO updatePost(PostDTO postDTO);

    void deletePost(int id);
}
