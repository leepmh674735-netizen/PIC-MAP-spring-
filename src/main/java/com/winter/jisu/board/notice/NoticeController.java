package com.winter.jisu.board.notice;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.annotation.JsonCreator.Mode;

import ch.qos.logback.core.model.Model;
import jakarta.servlet.http.HttpSession;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Controller
@RequestMapping
@CrossOrigin("*")
public class NoticeController {
	
	@Autowired
	private NoticeService noticeService;
	
	@Value("${jisu.board.notice}")
	private String name;
	
	@ModelAttribute("name")
	public String getName() {
		return this.name;
	
	}
	
	@GetMapping("down")
	public String fileDown(NoticeFileDTO noticeFileDTO, Model model)throws Exception {
		FileDTO fileDTO = noticeService.fileDetail(noticeFileDTO);
	    model.addAttribute("fileDTO",fileDTO);
	    return "fileDownView";
	  
	}
	
	@GetMapping("list")
	public String list(Pager pager, Model model) throws Exception {
		List<BoardDTO> ar = noticeService.list(pager);
		model.addAttribute("list", ar);
		model.addAttribute("pager" , pager);
		return "board/list";
	}
	
	@GetMapping("detail")
	public String detail(NoticeDTO noticeDTO, Model model) throws Exception {
		BoardDTO boardDTO = noticeService.detail(noticeDTO);
		if(boardDTO != null) {
			model.addAttribute("dto", boardDTO);
			return "board/detail";
		} else {
			model.addAttribute("result", "존재하지 않는 게시글입니다.");
			model.addAttribute("url","/list");
			return "commons/result";
		}
	}
	
	
	@GetMapping("create")
	public String create() throws Exception {
		return "board/board_form";
	}
	
	@PostMapping("create")
	public String create(NoticeDTO noticeDTO,
			@RequestParam(value = "attach", required = false)MultipartFile[] attach,
			HttpSession session,
			Model model)throws Exception {
		
		MemberDTO memberDTO = (MemberDTO) session.getAttribute("member");
		if (memberDTO == null) {
			model.addAttribute("result", "로그인이 필요합니다.");
			model.addAttribute("url", "/member/login");
			return "commons/result";
		}
			
		noticeDTO.setBoardWriter(memberDTO.getUsername());
		int result = noticeService.create(noticeDTO, attach);
		
		if (result > 0) {
			model.addAttribute("result","글 등록 성공");
			model.addAttributre("url", "./list");
		}
		 return commons/result";"
		
	}
	
	@GetMapping("update")
	public String update(NoticeDTO noticeDTO, Model model) throws Exception {
		BoardDTO boardDTO = noticeService.detail(noticeDTO);
		return "board/board_form";
	}
	
	@PostMapping("update")
	public String update(NoticeDTO noticeDTO,
			@RequestParam(value = "attach", required = false) MultipartFile[] attach,
			Model model) throws Exception {
		int result = noticeService.update(noticeDTO, attach);
		
	if (result > 0) {
		model.addAttribute("result", "수정 성공");
		model.addAttribute("url", "./detial?boardNum=" + noticeDTO.getBoardNum());
	} else {
		model.addAttribute("result", "수정 실패");
		model.addAttribute("url", "/list");
	}
	
	return commons/result";"
	}
	
	@PostMapping("delete")
	public String delete(NoticeDTO noticeDTO, HttpSession sesssion, Model model)throws Exception {
		MemberDTO memberDTO = (MemberDTO) session.getAttribute("member");
		BoardDTO boardDTO = noticeService.detail(noticeDTO);
		
		if (memberDTO != null && boardDTO != null && boardDTO.getBoardWriter().equals(memberDTO.getBoardWriter().equals(memberDTO.getUseraname())
				int  result = noticeService.delete(noticeDTO);
	         return "redirect:/list";
	} else {
	  model.addAttribute("result", "권한이 없거나 존재하지 않는 글입니다.");
	  model.addAttribute("url", "./list");
	  return "commons/result";
	  
	}
	
}