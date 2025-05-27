package com.ssafy.trip.model.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ssafy.trip.model.dao.GugunDao;
import com.ssafy.trip.model.dto.Gugun;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BasicGugunService implements GugunService {

	private final GugunDao gDao;

	@Override
	public List<Gugun> select(int sidoCode) {
		return gDao.select(sidoCode);
	}

}
