package com.ssafy.trip.model.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ssafy.trip.model.dao.ContentTypeDao;
import com.ssafy.trip.model.dto.ContentType;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BasicContentTypeService implements ContentTypeService {
	private final ContentTypeDao ctDao;
	
	@Override
	public List<ContentType> select() {
		return ctDao.select();
	}

}
