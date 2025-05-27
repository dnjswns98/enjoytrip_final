package com.ssafy.trip.model.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ssafy.trip.model.dao.PathDao;
import com.ssafy.trip.model.dao.PlanDao;
import com.ssafy.trip.model.dto.Path;
import com.ssafy.trip.model.dto.Plan;
import com.ssafy.trip.model.dto.PlanWithPaths;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BasicPlanService implements PlanService {
	private final PlanDao planDao;
	private final PathDao pathDao;

	@Override
	@Transactional
	public PlanWithPaths insert(Plan plan) {
		planDao.insert(plan);
		plan = planDao.selectLatest(plan.getUserUid());
		PlanWithPaths pwp = new PlanWithPaths(plan.getId(), plan.getUserUid(), plan.getDesc(), plan.getCreateDateTime(),
				plan.getModifyDateTime(),plan.getTitle(), null, false, false);
		pwp.setPaths(pathDao.select(pwp.getId()));
		return pwp;
	}

	@Override
	@Transactional
	public int update(PlanWithPaths pwp) {
		Plan plan = new Plan(pwp.getId(), pwp.getUserUid(), pwp.getDesc(), pwp.getCreateDateTime(),
				pwp.getModifyDateTime(),pwp.getTitle());
		List<Path> paths = pwp.getPaths();
		int result = 0;
		if (pwp.getIsPlanDirty()) {
			result += planDao.update(plan);
		}
		if (pwp.getIsPathsDirty()) {
			result += pathDao.deleteByPlan(plan.getId());
			for (Path path : paths) {
				path.setPlanId(plan.getId());
				result += pathDao.insert(path);
			}
		}
		return result;
	}

	@Override
	@Transactional
	public int delete(int planId) {
		int result = 0;
		result += pathDao.deleteByPlan(planId);
		result += planDao.delete(planId);
		return result;
	}

	@Override
	@Transactional
	public int deleteByUid(int uid) {
		int result = 0;
		for (Plan plan : planDao.selectByUid(uid)) {
			result += pathDao.deleteByPlan(plan.getId());
		}
		planDao.deleteByUid(uid);
		return result;
	}

	@Override
	public List<Plan> select(String email) {
		return planDao.select(email);
	}

	@Override
	@Transactional
	public PlanWithPaths selectDetail(int planId) {
		Plan plan = planDao.selectDetail(planId);
		PlanWithPaths pwp = new PlanWithPaths(plan.getId(), plan.getUserUid(), plan.getDesc(), plan.getCreateDateTime(),
				plan.getModifyDateTime(),plan.getTitle(), null, false, false);
		pwp.setPaths(pathDao.select(pwp.getId()));
		return pwp;
	}
}
