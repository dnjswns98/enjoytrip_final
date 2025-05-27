package com.ssafy.trip.model.dao;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.ssafy.trip.model.dto.Path;

@Mapper
public interface PathDao {
	public int insert(Path path);
	public List<Path> select(int planId);
	public int deleteByPlan(int planId);
}
