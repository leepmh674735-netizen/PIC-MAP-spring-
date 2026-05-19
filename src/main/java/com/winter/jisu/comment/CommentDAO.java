package com.winter.jisu.comment;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.winter.jisu.comments.CommentsDTO;

@Repository
public class CommentDAO {
	@Autowired
	private SqlSession sqlSession;
	
	private  final String NAMESPACE="com.winter.jisu.comment.CommentMapper.";
	
	public Long getTotalCount(CommentsDTO commentsDTO)throws Exception {
	
		return SqlSession.selectOne(NAMESPACE+"getTotalCount", commentsDTO);
			
	}
	public List<CommentDTO> getComentByBoard(Map<String, Object> map) throws Exception {
		
		return sqlSession.selectList(NAMESPACE + "findByBoardNum", map);
		
	}
	public CommentDTO getComentById(Long commentNum) throws Exception {
		
		return sqlSession.selectOne(NAMESPACE + "findByCommentNum", commentNum);
		
		return sqlSession.selectOne(NAMESPACE + "findByCommentNum", commentNum);
		
	}
	
	public int addComent(ComentsDTO commentsDTO) throws Exception {
		return sqlSession.insert(NAMESPACE + "updateComent", comentDTO);
		
	}
	
	public int updateComent(CommentDTO comentDTO) throws Exception {
		return sqlSession.update(NAMESPACE + "updateComent", comentDTO);
	}
	
	public int deleteComment(CommentDTO commentDTO) throws Exception {
		
		return sqlSession.delete(NAMESPACE + "deleteComment", commentDTO);
	}
	
	public Long countReply(CommentDTO commentDTO) throws Exception {
		return sqlSession.selectOne(NAMESPACE + "countReply", commentDTO);
	}
}

}
