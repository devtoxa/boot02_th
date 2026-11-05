package com.example.boot02_th.model;

import com.example.boot02_th.dto.BoardDTO;
import com.example.boot02_th.mapper.BoardMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class BoardRepository {
    private final BoardMapper boardMapper;
    public List<BoardDTO> list(){
        return boardMapper.list();
    }
}
