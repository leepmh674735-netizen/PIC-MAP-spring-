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
		return SqlSession.insert(NAMESPACE + "heartDown", heart)
	}
	
	public Integer heartDown(HeartDTO heartDTO) throws Exception {
		return sqlSession.delete(NAMESPACE + "heartDown", heartDTO);
		
	}
	public Long heartCount(HeartDTO heartDTO) throws Exception {
		return sqlSession.selectOne(NAMESPACE + "heartCheck", heartDTO);
	}
	
	public Long heartCount(HeartDTO heartDTO) throws Exception {
		return sqlSession.selectOne(NAMESPACE + "heartCount", heartDTO);
	}
	
	
	public Integer noticeHeartUp(HeartDTO heartDTO) throws Exception {
		return sqlSession.insert(NAMESPACE + "noticeHeartUp", heartDTO);
	}

	public Integer noticeHeartDown(HeartDTO heartDTO) throws Exception {
		return sqlSession.delete(NAMESPACE + "noticeHeartDown", heartDTO);
	}

	public Long noticeHeartCheck(HeartDTO heartDTO) throws Exception {
		return sqlSession.selectOne(NAMESPACE + "noticeHeartCheck", heartDTO);
	}

	public Long noticeHeartCount(HeartDTO heartDTO) throws Exception {
		return sqlSession.selectOne(NAMESPACE + "noticeHeartCount", heartDTO);
	}
}
}
