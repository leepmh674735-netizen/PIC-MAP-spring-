package com.winter.jisu.account;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
public class AccoutDTO {
	
	private String accountNum;
	private String username;
	private Long productNum;
	private String accountPw;
	private Long acccountBalance;
	private LocalDateTime accountDate;

}