package com.blog.BloggingProject.exception;

public class PostNotFoundException extends RuntimeException {

    public PostNotFoundException(int id) {
        super("Post not found with ID: " + id);
    }
}
