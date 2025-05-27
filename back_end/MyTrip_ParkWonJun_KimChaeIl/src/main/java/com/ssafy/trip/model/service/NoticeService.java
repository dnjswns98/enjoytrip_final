package com.ssafy.trip.model.service;

import java.util.List;

import com.ssafy.trip.model.dto.Notice;
import com.ssafy.trip.model.dto.SearchCondition;

public interface NoticeService {
	public int insert(Notice notice);
	
	public int update(Notice notice);
	
	public int delete(int id);
	
	public List<Notice> select(SearchCondition condition);
	
	public int count(SearchCondition condition);
	
	public Notice selectDetail(int id);
}
