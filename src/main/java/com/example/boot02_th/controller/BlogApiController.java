package com.example.boot02_th.controller;

import com.example.boot02_th.dto.Article;
import com.example.boot02_th.model.BlogService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class BlogApiController {
    final private BlogService blogService;

    @DeleteMapping("article/{id}")
    public ResponseEntity<Void> deleteArticle(@PathVariable Long id) {
        int result = blogService.delete(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("article")
    public ResponseEntity<Void> createArticle(@RequestBody Article article) {
        blogService.insert(article);
        return ResponseEntity.ok().build();
    }
    @PutMapping("article")
    public ResponseEntity<Void> updateArticle(@RequestBody Article article) {
        System.out.println(article.getId()+"/"+article.getTitle()+"/"+article.getContent());
        int result = blogService.update(article);
        return ResponseEntity.ok().build();
    }

}
