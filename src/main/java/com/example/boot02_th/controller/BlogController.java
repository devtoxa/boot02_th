package com.example.boot02_th.controller;

import com.example.boot02_th.dto.Article;
import com.example.boot02_th.model.BlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class BlogController {
    @Autowired
    private BlogService blogService;

    @GetMapping("/articles")
    public String getArticles(Model model) {
        List<Article> articles = blogService.findAll();
        model.addAttribute("articles", articles);
        return "articleList";
    }

    @GetMapping("/article/{id}")
    public String getArticles(Model model, @PathVariable Long id) {
        System.out.println(id);
        Article article = blogService.find(id);
        model.addAttribute("article", article);
        return "article";
    }

    @GetMapping("/new-article")
    public String newArticle(@RequestParam(required = false) Long id, Model model) {
        System.out.println(id);
        if (id == null) {
            model.addAttribute("article", new Article());
        } else {
            Article article = blogService.find(id);
            model.addAttribute("article", article);
        }
        return "newArticle";
    }

    @PostMapping("/new-article")
    public String newArticle(Article article) {
        int result = blogService.insert(article);
        return "redirect:/articles";
    }
}
