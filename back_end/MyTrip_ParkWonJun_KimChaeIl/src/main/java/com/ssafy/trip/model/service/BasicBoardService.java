package com.ssafy.trip.model.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ssafy.trip.model.dao.BoardDao;
import com.ssafy.trip.model.dto.Board;
import com.ssafy.trip.model.dto.SearchCondition;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BasicBoardService implements BoardService{

	private final BoardDao dao;
	private final ReviewService rService;
	
	@Override
	public int registBoard(Board board) {
		return dao.insert(board);
	}

	@Override
	public void update(Board board) {
		dao.update(board);
	}

	@Override
	@Transactional
	public void delete(int id) {
		rService.deleteByBoard(id);
		dao.delete(id);
	}
	
	@Override
	public void deleteByUid(int uid) {
		dao.deleteByUid(uid);
	}

	@Override
	public Board select(int id) {
		return dao.selectDetail(id);
	}

	@Override
	public List<Board> search(Integer categoryId, SearchCondition condition) {
		return dao.select(categoryId,condition);
	}

	@Override
	public int count(Integer categoryId, SearchCondition condition) {
		return dao.count(categoryId,condition);
	}

	@Override
	public List<Board> selectByUid(int uid) {
		return dao.selectByUid(uid);
	}
}
