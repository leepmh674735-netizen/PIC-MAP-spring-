package com.winter.jisu.picmap.board;

import java.io.File;
import java.util.List;

import jakarta.servlet.http.HttpSession;

public interface BoardService {
	
	public List<BoardDTO> getList(Pager pager) throws Exception;
	
	public List<BoardDTO> boardDTO, MultipartFile[] files, HttpSession session) throws Exception;


}
