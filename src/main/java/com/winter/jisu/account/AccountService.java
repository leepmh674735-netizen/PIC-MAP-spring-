package com.winter.jisu.account;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(rollbackFor = Exception.class)
public class AccountService {
	
	@Autowired
	private AccountMapper accountMapper;
	
	public int create(AccoutDTO accountDTO) throws Exception {
		
		long time = System.currentTimeMillis();
		accountDTO.setAccountNum("ACC-" + time);
		
		if (accountDTO.getAcccountBalance() == null) {
			accountDTO.setAcccountBalance(0L);
			
		}
		
		int result = accountMapper.setCreate(accountDTO);
		
		return result;
	}

}