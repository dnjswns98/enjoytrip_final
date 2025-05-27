package com.ssafy.trip.model.dao;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.ssafy.trip.model.dto.Category;

@Mapper
public interface CategoryDao {
	public int insert(Category category);
	
	public int update(Category category);
	
	public int delete(int id);
	
	public List<Category> select();
}
