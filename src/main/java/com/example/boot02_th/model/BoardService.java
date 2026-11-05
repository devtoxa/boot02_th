package com.example.boot02_th.model;

import com.example.boot02_th.dto.BoardDTO;
import com.example.boot02_th.mapper.BoardMapper;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BoardService {
    private final BoardRepository boardRepository;
    public List<BoardDTO> list() {
        return boardRepository.list();
    }
}
