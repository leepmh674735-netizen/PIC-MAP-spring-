package com.winter.jisu.comment;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.winter.jisu.comment.CommentDAO;
import com.winter.jisu.heartComments.HeartCommentsDAO;
import com.winter.jisu.util.Scroller;

@Service
public class CommentService {

	@Autowired
	private CommentDAO commentDAO; 
	
	@Autowired
	private HeartCommentsDAO heartCommentDAO;

	
	public Long getTotalCount(CommentsDTO commentsDTO) throws Exception {
		
		return commentDAO.getTotalCount(commentsDTO);
	}

	
	public List<CommentDTO> getCommentsByBoard(CommentsDTO commentsDTO, Scroller scroller) throws Exception {
		
		Map<String, Object> map = new HashMap<String, Object>();
		map.put("commentsDTO", commentsDTO); 
		map.put("scroller", scroller); 
		
		return commentDAO.getComentByBoard(map);
	}

	
	
	public int addComment(CommentDTO commentsDTO) throws Exception {
		
		return commentDAO.addComment(commentsDTO);
	}

	
	public CommentDTO updateComment(Long commentNum, Long memberNum, String content) throws Exception {
		
		CommentDTO commentDTO = new CommentDTO();
		commentDTO.setCommentNum(commentNum);
		commentDTO.setMemberNum(memberNum); 
		commentDTO.setContent(content); 

		
		commentDAO.updateComent(commentDTO);

		
		return commentDAO.getComentById(commentNum);
	}

	
	public int deleteComment(Long commentNum, Long memberNum) throws Exception {
		
		CommentDTO commentDTO = new CommentDTO();
		commentDTO.setCommentNum(commentNum); 
		commentDTO.setMemberNum(memberNum); 
		
		Long replyCount = commentDAO.countReply(commentDTO);
		if(replyCount != 0L) {
			return 0;
		}
		
		heartCommentDAO.heartCommentsDelete(commentDTO.getCommentNum());

		
		return commentDAO.deleteComment(commentDTO);
	}

}