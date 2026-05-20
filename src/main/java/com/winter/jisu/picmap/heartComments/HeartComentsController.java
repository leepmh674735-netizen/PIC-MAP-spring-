package com.winter.jisu.picmap.heartComments;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/heartComments/")
public class HeartComentsController {
	@Autowired
	private HeartCommentsService heartCommentsService;
	
	@GetMapping("click")
	@ResponseBody
	public Integer heartCommentsClick(HeartCommentsDTO heartCommentsDTO, HttpSession session) throws Exception {
       return heartCommentsService.heartCommentsClick(heartCommentsDTO, session);
       
	}
	
	@GetMapping("count")
	@ResponseBody
	public Long heartCommentsCount(Long commentNum) throws Exception {
	     return heartCommentsService.heartCommentsCount(commentNum);
	}
	
	
	
	@GetMapping("check")
	@ResponseBody
	public Integer heartCommentsCheck(HeartCommentsDTO heartCommentsDTO, HttpSession session) throws Exception {
		return heartCommentsService.heartCommentsCheck(heartCommentsDTO, session);
	}
}
	}

}
