package com.example.boot02_th.mapper;

import com.example.boot02_th.dto.Article;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface BlogMapper {
    @Insert("insert into blog(title, content) values(#{title},#{content})")
    int insert(Article article);

    @Select("select * from blog order by id desc")
    List<Article> findAll();

    @Select("select * from blog where id = #{id}")
    Article find(Long id);

    @Update("update blog set title=#{title}, content=#{content}, updated_at=now() where id=#{id}")
    int update(Article article);

    @Delete("delete from blog where id =#{id}")
    int delete(Long id);
}
