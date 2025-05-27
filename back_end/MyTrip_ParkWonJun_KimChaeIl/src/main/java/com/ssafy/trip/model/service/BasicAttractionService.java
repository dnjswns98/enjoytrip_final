package com.ssafy.trip.model.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ssafy.trip.model.dao.AttractionDao;
import com.ssafy.trip.model.dto.Attraction;
import com.ssafy.trip.model.dto.SearchCondition;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BasicAttractionService implements AttractionService {
	private final AttractionDao aDao;

	@Override
	public List<Attraction> select(int sido, int gugun, int contentType, SearchCondition condition) {
		return aDao.select(sido, gugun, contentType, condition);
	}

	@Override
	public List<Attraction> search(int sido, int gugun, int contentType, SearchCondition condition) {
		return aDao.search(sido, gugun, contentType, condition);
	}

	@Override
	public Attraction selectDetail(int no) {
		return aDao.selectDetail(no);
	}

	@Override
	public int insert(Attraction attraction) {
		return aDao.insert(attraction);
	}

	@Override
	public int update(Attraction attraction) {
		return aDao.update(attraction);
	}

	@Override
	public int delete(int no) {
		return aDao.delete(no);
	}

	@Override
	public int count(int sido, int gugun, int contentType, SearchCondition condition) {
		return aDao.count(sido, gugun, contentType, condition);
	}

	@Override
	public int getMaleCount(int no) {
		return aDao.getMaleCount(no);
	}

	@Override
	public int getFemaleCount(int no) {
		return aDao.getFemaleCount(no);
	}
}
