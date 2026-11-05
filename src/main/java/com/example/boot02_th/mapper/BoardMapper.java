package com.example.boot02_th.mapper;

import com.example.boot02_th.dto.BoardDTO;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface BoardMapper {
    @Select("select * from board")
    List<BoardDTO> list();
}