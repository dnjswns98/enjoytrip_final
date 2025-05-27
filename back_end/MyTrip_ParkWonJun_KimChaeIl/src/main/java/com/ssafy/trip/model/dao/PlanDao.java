package com.ssafy.trip.model.dao;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.ssafy.trip.model.dto.Plan;

@Mapper
public interface PlanDao {
	public int insert(Plan plan);
	
	public List<Plan> select(String email);
	public List<Plan> selectByUid(int uid);
	public Plan selectLatest(int uid);
	public Plan selectDetail(int id);
	
	public int update(Plan plan);
	
	public int delete(int id);
	public int deleteByUid(int uid);
}
