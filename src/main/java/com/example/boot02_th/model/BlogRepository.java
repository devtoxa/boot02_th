package com.example.boot02_th.model;

import com.example.boot02_th.dto.Article;
import com.example.boot02_th.mapper.BlogMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class BlogRepository {
    @Autowired
    private BlogMapper blogMapper;
    public int insert(Article article) {
        return blogMapper.insert(article);
    }

    public List<Article> findAll() {
        return blogMapper.findAll();
    }

    public Article find(Long id) {
        return blogMapper.find(id);
    }

    public int delete(Long id) {
        return blogMapper.delete(id);
    }

    public int update(Article article) {
        return blogMapper.update(article);
    }
}
