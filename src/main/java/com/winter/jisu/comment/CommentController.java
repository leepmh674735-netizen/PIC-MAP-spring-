package com.winter.jisu.comment;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.winter.jisu.comments.CommentsDTO;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/comment")
public class CommentController {
	
	@Autowired
	private CommentService commentService;
	
	@Autowired
	private MemberService memberService;
	
	@PostMapping("/list")
	@ResponseBody 
	public List<CommentDTO> getCommentsByBoard(CommentsDTO commentsDTO, Model model, Scroller scroller,
			HttpSession session) throws Exception {
		
		List<CommentDTO> comments = commentService.getCommentsByBoard(commentsDTO, scroller);
		return comments; 
	}

	
	@GetMapping("/list")
	public void getCommentsPage(Model model, HttpSession session) throws Exception {
		
		MemberDTO member = (MemberDTO) session.getAttribute("member");
		model.addAttribute("member", member); 
	}

	
	@GetMapping("getTotalCount")
	@ResponseBody 
	public Long getTotalCount(CommentsDTO commentsDTO) throws Exception {
		// 서비스 계층을 호출하여 특정 게시글의 댓글 수를 반환함
		return commentService.getTotalCount(commentsDTO);
	}

	
	@PostMapping("/add")
	public String addComment(@RequestParam Long boardNum, 
			                 @RequestParam String content, HttpSession session,
			                   Module model) throws Exception {
		
		memberDTO memberDTO = (MemberDTO) session.getAttribute("member");
		if (memberDTO == null) {
			return "로그인이 필요합니다."; 
		}
		Long memberNum = memberDTO.getMemberNum();
		if (memberNum == null) {
			return "회원 정보가 잘못되었습니다."; 
		}

		
		CommentsDTO commentsDTO = new CommentsDTO();
		commentsDTO.setBoardNum(boardNum);
		commentsDTO.setMemberNum(memberNum);
		content = content.replace("<", "&lt");
		content = content.replace(">", "&gt");
		commentsDTO.setContent(content);

		
		int result = commentService.addComment(commentsDTO);
		if (result <= 0) {
			
			model.addAttribute("msg", "fail"); 
			
		} else {
			
			model.addAttribute("msg", "success"); 
		}

		
		return "commons/result";
	}
	
	
}
