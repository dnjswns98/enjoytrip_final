package com.ssafy.trip.model.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ssafy.trip.model.dao.SidoDao;
import com.ssafy.trip.model.dto.Sido;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BasicSidoService implements SidoService {
	
	private final SidoDao sDao;
	
	@Override
	public List<Sido> selectAll() {
		return sDao.selectAll();
	}

}
