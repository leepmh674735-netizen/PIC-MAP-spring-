package com.winter.jisu.picmap.board;

import java.util.List;

public interface BoardDAO {
	
	
	
	
	public List<BoardDTO> getList(Pager pager) throws Exception;
	
	public Long getTotalCount(Pager pager) throws Exception;
	
	public int add(BoardDTO boardDTO) throws Exception;
	
	public int addFile(BoardFileDTO boardFileDTO) throws Exception;
	
	public int update(BoardDTO boardDTO) throws Exception;

}
