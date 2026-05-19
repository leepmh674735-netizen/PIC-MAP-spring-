package com.winter.jisu.heart;

import org.apache.ibatis.session.SqlSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class HeartDAO {
	@Autowired
	private SqlSession sqlSession;
	
	private final String NAMESPACE = "com.winter.jisu.heart.HeartMapper.";
	
	public Integer heartUp(HeartDTO heartDTO) throws Exception {
		return SqlSession
	}
	

}
