package com.winter.jisu.heart;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/heart")
public class HeartController {
	@Autowired
	private HeartService heartService;
	
	@GetMapping("click")
	@ResponseBody
	public Integer hartClick(HeartDTO heartDTO, HttpSession session) throws Exception {
		return heartService.heartClick(heartDTO, session);
	}
	
	@GetMapping("check")
	@ResponseBody
	public Integer heartCheck(HeartDTO heartDTO, HttpSession session) throws Exception {
		return heartService.heartCheck(heartDTO, session);
	}
		
	@GetMapping("count")
	@ResponseBody
	public Long heartCount(HeartDTO heartDTO) throws Exception {
		return heartService.heartCount(heartDTO);
		
	}
	
	@GetMapping("noticeClick")
	@ResponseBody
	public Integer noticeHeartClick(HeartDTO heartDTO, HttpSession session) throws Exception {
		return heartService.noticeHeartClick(heartDTO, session);
		
	@GetMapping("noticeCount")
	@ResponseBody
	public Long noticeHeartCount(HeartDTO heartDTO) throws Exception {
		return heartService.noticeHeartCount(heartDTO);
	}
	

}
