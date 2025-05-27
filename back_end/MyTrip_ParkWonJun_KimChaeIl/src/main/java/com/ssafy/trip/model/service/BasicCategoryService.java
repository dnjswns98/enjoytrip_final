package com.ssafy.trip.model.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ssafy.trip.model.dao.CategoryDao;
import com.ssafy.trip.model.dto.Category;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BasicCategoryService implements CategoryService {

	private final CategoryDao cDao;
	
	@Override
	public int insert(Category category) {
		return cDao.insert(category);
	}

	@Override
	public int update(Category category) {
		return cDao.update(category);
	}

	@Override
	public int delete(int id) {
		return cDao.delete(id);
	}

	@Override
	public List<Category> select() {
		return cDao.select();
	}

}
