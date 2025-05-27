package com.ssafy.trip.model.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ssafy.trip.model.dao.NoticeDao;
import com.ssafy.trip.model.dto.Notice;
import com.ssafy.trip.model.dto.SearchCondition;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BasicNoticeService implements NoticeService {

	private final NoticeDao nDao;
	
	@Override
	public int insert(Notice notice) {
		return nDao.insert(notice);
	}

	@Override
	public int update(Notice notice) {
		return nDao.update(notice);
	}

	@Override
	public int delete(int id) {
		return nDao.delete(id);
	}

	@Override
	public Notice selectDetail(int id) {
		return nDao.selectDetail(id);
	}

	@Override
	public List<Notice> select(SearchCondition condition) {
		return nDao.select(condition);
	}

	@Override
	public int count(SearchCondition condition) {
		return nDao.count(condition);
	}

}
