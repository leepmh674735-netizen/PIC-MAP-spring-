package com.winter.jisu.account;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.http.HttpSession;
import jakarta.websocket.Session;



@Controller
@RequestMapping("/accoount/*")
public class AccountController {
	
	@Autowired
	private AccountService accountService;
	
	
	@GetMapping("create")
	public void create() throws Exception {
		
	}
	
	
	@PostMapping("create")
	public String create(AccoutDTO accountDTO, HttpSession seesion) throws Exception {
		
		MemberDTO memberDTO = (MemberDTO) session.getAttribute("member");
		
		
		if (memberDTO == null) {
			return "redirect:/member/login";
		}
		
		
		accountDTO.setUsername(memberDTO.getUsername());
		
		
		int result = accountService.create(accountDTO);
		
		return "reditect:/";
	}
}