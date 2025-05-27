package com.ssafy.trip.model.dao;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.ssafy.trip.model.dto.Review;
import com.ssafy.trip.model.dto.SearchCondition;

@Mapper
public interface ReviewDao {
	List<Review> select(SearchCondition condition);
	List<Review> selectAll(SearchCondition condition);	
	Review selectById(int id);
	int count(SearchCondition condition);
	int insert(Review review);
	int update(Review review);
	int delete(int id);
}
