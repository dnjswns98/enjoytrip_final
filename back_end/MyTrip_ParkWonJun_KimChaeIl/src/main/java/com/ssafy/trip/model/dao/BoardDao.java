package com.ssafy.trip.model.dao;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.SelectProvider;

import com.ssafy.trip.model.dto.Board;
import com.ssafy.trip.model.dto.SearchCondition;

@Mapper
public interface BoardDao {
	public int insert(Board board);
	
	public int update(Board board);
	
	public int delete(int id);
	
	public int deleteByUid(int uid);
	
//	public List<Board> selectAll();
	
	public Board selectDetail(int id);
	
	List<Board> select(Integer categoryId, SearchCondition condition);

	public int count(Integer categoryId, SearchCondition condition);
	
	public List<Board> selectByUid(int uid);
}
