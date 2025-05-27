package com.ssafy.trip.model.dao;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.ssafy.trip.model.dto.Attraction;
import com.ssafy.trip.model.dto.SearchCondition;

@Mapper
public interface AttractionDao {
	public List<Attraction> select(int sido, int gugun, int contentType, SearchCondition condition);
	public List<Attraction> search(int sido, int gugun, int contentType, SearchCondition condition);
	public Attraction selectDetail(int no);
	public int insert(Attraction attraction);
	public int update(Attraction attraction);
	public int delete(int no);
	public int count(int sido, int gugun, int contentType, SearchCondition condition);
	public int getFemaleCount(int no);
	public int getMaleCount(int no);
}
