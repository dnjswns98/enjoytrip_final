package com.ssafy.trip.model.service;

import java.util.List;

import com.ssafy.trip.model.dto.Gugun;

public interface GugunService {
	List<Gugun> select(int sidoCode);
}
