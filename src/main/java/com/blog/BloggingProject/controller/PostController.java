package com.blog.BloggingProject.controller;

import com.blog.BloggingProject.dto.PostDTO;
import com.blog.BloggingProject.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PostController {

    @Autowired
    private PostService postService;

    @GetMapping("/")
    public String homePage(Model model) {
        model.addAttribute("listPosts", postService.getAllPosts());
        return "index";
    }

    @GetMapping("/new")
    public String newPost(Model model) {
        model.addAttribute("post", new PostDTO());
        return "newPost";
    }

    @PostMapping("/save")
    public String savePost(@ModelAttribute("post") PostDTO postDTO) {
        postService.createPost(postDTO);
        return "redirect:/";
    }

    // Bug fix: was passing Optional<Post> to view — now resolves to actual PostDTO
    @GetMapping("/edit/{id}")
    public String editPost(@PathVariable int id, Model model) {
        model.addAttribute("post", postService.getPostById(id));
        return "editPost";
    }

    @PostMapping("/update")
    public String updatePost(@ModelAttribute("post") PostDTO postDTO) {
        postService.updatePost(postDTO);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deletePost(@PathVariable int id) {
        postService.deletePost(id);
        return "redirect:/";
    }
}
