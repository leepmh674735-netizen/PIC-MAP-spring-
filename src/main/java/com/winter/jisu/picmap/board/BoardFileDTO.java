package com.winter.jisu.picmap.board;

import com.winter.jisu.files.FileDTO;

public class BoardFileDTO extends FileDTO {
	
	private Long boardNum;
	
	public Long boardNum() {
		return boardNum;
	}
		
	public void setBoardNum(Long boardNum) {
		this.boardNum = boardNum;
	}
}