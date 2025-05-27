package com.ssafy.trip.model.service;

import java.util.List;

import com.ssafy.trip.model.dto.Plan;
//import com.ssafy.trip.model.dto.Path;
import com.ssafy.trip.model.dto.PlanWithPaths;

public interface PlanService {
	public PlanWithPaths insert(Plan plan); //계획 추가
	
	public int update(PlanWithPaths pwp); //계획 수정
	
	public int delete(int planId); //계획 삭제
	public int deleteByUid(int uid); //사용자 삭제에 의한 계획 삭제	
	
	public List<Plan> select(String email); //사용자의 모든 계획
	public PlanWithPaths selectDetail(int planId); //사용자의 특정 계획
}
