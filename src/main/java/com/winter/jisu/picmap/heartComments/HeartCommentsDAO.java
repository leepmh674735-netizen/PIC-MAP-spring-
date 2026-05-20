package com.winter.jisu.picmap.heartComments;

import org.apache.ibatis.session.SqlSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class HeartCommentsDAO {
	@Autowired
	private SqlSession sqlSeesion;
	
	private final String NAMESPACE = "com.winter.jisu.picmap.heartComments.HeartCommentsDAO.";

	
	public Long heartCommentsCheck(HeartCommentsDTO heartCommentsDTO) throws Exception {
		return sqlSeesion.selectOne(NAMESPACE + "heartCommentsCheck", heartCommentsDTO);
	}
	
	
	public int heartCommentsUp(HeartCommentsDTO heartCommentsDTO) throws Exception {
		return sqlSeesion.insert(NAMESPACE + "heartCommentsUp", heartCommentsDTO);
	}
	
	
	public int heartCommentsDown(HeartCommentsDTO heartCommentsDTO) throws Exception {
		return sqlSeesion.delete(NAMESPACE + "heartCommentsDown", heartCommentsDTO);
		
	}
	
	public Long heartCommentsCountsCount(Long commentNum) throws Exception {
		return sqlSeesion.selectOne(NAMESPACE + "heartComentsCount", commentNum);
	}
	
	public Integer heartCommentsDelete(Long commentNum) throws Exception {
		return sqlSeesion.delete(NAMESPACE + "heartCommentsDelete", commentNum);
	}
}