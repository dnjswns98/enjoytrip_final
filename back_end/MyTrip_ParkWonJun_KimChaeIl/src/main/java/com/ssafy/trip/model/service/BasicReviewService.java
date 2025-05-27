package com.ssafy.trip.model.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ssafy.trip.model.dao.ReviewDao;
import com.ssafy.trip.model.dto.Review;
import com.ssafy.trip.model.dto.SearchCondition;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BasicReviewService implements ReviewService {

	private final ReviewDao rDao;

	@Override
	public List<Review> select(SearchCondition condition) {
		return rDao.select(condition);
	}

	@Override
	public Review selectById(int id) {
		return rDao.selectById(id);
	}

	@Override
	public int count(SearchCondition condition) {
		return rDao.count(condition);
	}

	@Override
	public int insert(Review review) {
		return rDao.insert(review);
	}

	@Override
	public int update(Review review) {
		return rDao.update(review);
	}

	@Override
	public int delete(int id) {
		return rDao.delete(id);
	}

	@Override
	@Transactional
	public int deleteByBoard(Integer boardId) {
		List<Review> targets = rDao.selectAll(new SearchCondition("board_id", boardId.toString(), 0));
		for (Review target : targets) {
			rDao.delete(target.getId());
		}
		return targets.size();
	}

	public int deleteByUid(Integer uid) {
		List<Review> targets = rDao.selectAll(new SearchCondition("user_uid", uid.toString(), 0));
		for (Review target : targets) {
			rDao.delete(target.getId());
		}
		return targets.size();
	}

}
