package com.winter.jisu.picmap.board;

import java.io.File;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import jakarta.servlet.http.HttpSession;

public interface BoardService {
	
	public List<BoardDTO> getList(Pager pager) throws Exception;
	
   public int add(BoardDTO boardDTO, MultipartFile[] files, HttpSession session) throws Exception;

}
