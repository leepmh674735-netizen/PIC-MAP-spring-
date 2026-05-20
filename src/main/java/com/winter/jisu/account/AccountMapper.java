package com.winter.jisu.account;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface AccountMapper {
	
	int setCreate(AccoutDTO accountDTO)throws Exception;
	

}
