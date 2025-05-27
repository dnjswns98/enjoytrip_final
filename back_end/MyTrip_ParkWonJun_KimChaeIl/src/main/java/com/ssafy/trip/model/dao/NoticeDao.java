package com.ssafy.trip.model.dao;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.ssafy.trip.model.dto.Notice;
import com.ssafy.trip.model.dto.SearchCondition;

@Mapper
public interface NoticeDao {
	public int insert(Notice notice);
	
	public int update(Notice notice);
	
	public int delete(int id);
	
	public List<Notice> select(SearchCondition condition);
	
	public int count(SearchCondition condition);
	
	public Notice selectDetail(int id);
}
