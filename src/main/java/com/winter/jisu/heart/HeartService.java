package com.winter.jisu.heart;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.servlet.http.HttpSession;



@Service
public class HeartService {
	
	@Autowired
	private HeartDAO heartDAO;
	
public Integer heartClick(HeartDTO heartDTO, HttpSession session) throws Exception {
		Integer checker = heartCheck(heartDTO, session);
	     if (checker == - 1000) {
	    	 return - 1000;
	     } else if (checker == 0) {
	    	  return -1000;
	     } else if (checker == 0) {
	    	 return ~heartDAO.heartDown(heartDTO) + 1; 
	     } else {
	    	 return heartDAO.heartUp(heartDTO);
	     }
	
	     public Interger heatCheck(HeartDTO heartDTO, HttpSession session) throws Exception {
	    	 MemberDTO memberDTO = (MemberDTO) session.getAttribute("member");
	    	 if ( memberDTO != null) {
	    		 heartDTO.setMemberNum(memberDTO.getMemberNum());
	    		 heartDTO.setHeartNum(heartDAO.noticeHeartCheck(heartDTO));
	    		 if (heartDTO.getHearNum() != null) return 0;
	    		 else 
	    			 return 1;
	    	 } else {
	    		 return -1000;
	    	 }
	     }
	
	     
	     public Long heartCount(HeartDTO heartDTO) throws Exception {
	    	 return heartDAO.heartCount(heartDTO);
	     }
	     
	     
	     
	     public Integer noticeHeartClick(HeartDTO heartDTO, HttpSession session) throws Exception {
	    	 Integer checker = noticeHeartCheck(heartDTO, session);
	     } if (check == -1000) {
	    	 return -1000;
	     } else if (check == 0) {
	    	 return ~heatDAO.noticeHeartDown(heartDTO) + 1;
	     } else {
	    	 return heartDAO.noticeHeartUp(hearDTO);
	     }
}


public Integer noticeHeartCheck(HeartDTO heartDTO, HttpSession session) throws Exception {
	MemberDTO memberDTO = (MemberDTO) session.getAttribute("member");
	if (memberDTO != null) {
		heartDTO.setMemberNum(memberDTO.getMemberNum());
		heartDTO.setHeartNum(heartDAO.noticeHeartCheck(heartDTO));
		if (heartDTO.getHearNum() ! null) return 0;
		else 
			return 1;
	} else {
		return -1000;
	}
}


public Long noticeHeartCount(HeartDTO) throws Exception {
	return heartDAO.noticeHeartCount(HeartDTO);
}

}     