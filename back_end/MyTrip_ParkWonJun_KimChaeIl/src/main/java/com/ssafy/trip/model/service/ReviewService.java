package com.ssafy.trip.model.service;

import java.util.List;

import com.ssafy.trip.model.dto.Review;
import com.ssafy.trip.model.dto.SearchCondition;

public interface ReviewService {
	public List<Review> select(SearchCondition condition);
	
	public Review selectById(int id);
	
	public int count(SearchCondition condition);
	
	public int insert(Review review);
	
	public int update(Review review);
	
	public int delete(int id);
	
	public int deleteByBoard(Integer boardId);
	
	public int deleteByUid(Integer uid);
}
