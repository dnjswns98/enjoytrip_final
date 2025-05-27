package com.ssafy.trip.model.service;

import java.util.List;

import com.ssafy.trip.model.dto.Category;

public interface CategoryService {
	public int insert(Category category);
	
	public int update(Category category);
	
	public int delete(int id);
	
	public List<Category> select();
}
