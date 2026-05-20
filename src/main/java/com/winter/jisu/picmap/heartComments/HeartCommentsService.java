package com.winter.jisu.picmap.heartComments;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.servlet.http.HttpSession;



@Service
public class HeartCommentsService {
	@Autowired
	private HeartCommentsDAO heartCommentsDAO;
	
	
	public Integer heartCommentsClick(HeartCommentsDTO heartCommetsDTO, HttpSession session) throws Exception {
	
		MemberDTO memberDTO = (MemberDTO) session.getAttribute("member");
		if (memberDTO == null) {
			return - 1000;
		}
		
		heartCommentsDTO.setMemberNum(memberDTO.getMemberNum());
		
		
		Long heartCommentNum = heartCommentsDAO.heartCommetsCheck(heartCommentsDTO);
		if  (heartCommentNum != null) {
			
			heartCommetsDTO.setHeartCommentNum(hartCommentNum);
			return ~heartCommentsDAO.heartCommentsDown(heartCommentsDTO) + 1;
		} else {
			
			return heartCommentsDAO.heartCommentsUp(hearCommentsDTO);
		}
	}
		
     public long heartCommentsCount(Long commentNum) throws Exception {
    	 return heartCommentsDAO.heartsDAO.heartcommentsCount(comnmentNum);
     }