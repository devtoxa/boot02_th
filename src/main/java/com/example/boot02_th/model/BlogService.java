package com.example.boot02_th.model;

import com.example.boot02_th.dto.Article;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BlogService {
    @Autowired
    private BlogRepository blogRepository;
    public int insert(Article article) {
        return blogRepository.insert(article);
    }
    public List<Article> findAll(){
        return blogRepository.findAll();
    }

    public Article find(Long id) {
        return blogRepository.find(id);
    }

    public int delete(Long id) {
        return blogRepository.delete(id);
    }

    public int update(Article article) {
        return blogRepository.update(article);
    }
}
