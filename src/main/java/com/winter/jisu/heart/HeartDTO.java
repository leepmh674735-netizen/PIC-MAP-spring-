package com.winter.jisu.heart;

public class HeartDTO {
	private Long heartNum;
	private Long boardNum;
	private Long memberNum;
	public  Long getHearNum() {
		return heartNum;
	}
	public void setHearNum(Long heartNum) {
		this.heartNum = heartNum;
	}
	public Long getBoardNum() {
		return boardNum;		
	}
	public void setBoardNum(Long boardNum) {
		this.boardNum = boardNum;	
	}
	public Long getMemberNum() {
		return memberNum;
	}
	public void setMemberNum(Long memberNum) {
		this.memberNum = memberNum;
	}
}