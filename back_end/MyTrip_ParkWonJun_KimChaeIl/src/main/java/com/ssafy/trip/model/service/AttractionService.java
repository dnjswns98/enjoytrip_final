package com.ssafy.trip.model.service;

import java.util.List;

import com.ssafy.trip.model.dto.Attraction;
import com.ssafy.trip.model.dto.SearchCondition;

public interface AttractionService {
	public List<Attraction> select(int sido, int gugun, int contentType, SearchCondition condition);
	public List<Attraction> search(int sido, int gugun, int contentType, SearchCondition condition);
	public Attraction selectDetail(int no);
	public int insert(Attraction attraction);
	public int update(Attraction attraction);
	public int delete(int no);
	public int count(int sido, int gugun, int contentType, SearchCondition condition);
	public int getMaleCount(int no);
	public int getFemaleCount(int no);
}
