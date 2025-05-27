package com.ssafy.trip.model.service;

import java.util.List;

import com.ssafy.trip.model.dto.Board;
import com.ssafy.trip.model.dto.SearchCondition;

public interface BoardService {
	public int registBoard(Board board);
	
	public void update(Board board);
	
	public void delete(int id);
	
	public void deleteByUid(int uid);
	
//	public List<Board> selectAll();
	
	public Board select(int id);
	
    List<Board> search(Integer categoryId, SearchCondition condition);
    
    int count(Integer categoryId, SearchCondition condition);
    
    List<Board> selectByUid(int uid);
}
