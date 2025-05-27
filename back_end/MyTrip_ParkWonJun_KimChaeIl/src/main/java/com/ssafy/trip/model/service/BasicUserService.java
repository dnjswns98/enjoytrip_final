package com.ssafy.trip.model.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ssafy.trip.exception.RecordNotFoundException;
import com.ssafy.trip.model.dao.BoardDao;
import com.ssafy.trip.model.dao.UserDao;
import com.ssafy.trip.model.dto.SearchCondition;
import com.ssafy.trip.model.dto.User;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BasicUserService implements UserService{
	private final UserDao uDao;
	private final BoardDao bDao;
	private final PlanService pService;
	private final ReviewService rService;

	@Override
	public int registUser(User user) {
		return uDao.insert(user);
	}

	@Override
	public User login(String email, String password) {
		User user = uDao.select(email);
		if(user != null && user.getPassword().equals(password)) {
			return user;
		} else {
			throw new RecordNotFoundException("email/password 확인");
		}
	}
	
	@Override
	public User select(String email) {
		return uDao.select(email);
	}
	
	@Override
	public User selectByNickName(String nickName) {
		return uDao.selectByNickName(nickName);
	}
	
	@Override
	public User selectDetailWithBoard(String email) {
		return uDao.selectDetailWithBoard(email);
	}

	@Override
	public int update(User user) {
		return uDao.update(user);
	}

	@Override
	@Transactional
	public int delete(int uid) {
		rService.deleteByUid(uid);
		bDao.deleteByUid(uid);
		pService.deleteByUid(uid);
		return uDao.delete(uid);
	}

	@Override
	public void updateProfile(String email, byte[] profile) {
		uDao.updateProfile(email, profile);
	}

	@Override
	public void updateRefreshToken(String email, String refreshToken) {
	    User user = uDao.select(email); // 기존 유저 정보 조회
	    if (user != null) {
	        user.setRefresh(refreshToken);
	        uDao.update(user); // update()는 refreshToken까지 반영하도록 구현돼 있어야 해
	    }
	}

	@Override
	public int grant(String email) {
		return uDao.grant(email);
	}

	@Override
	public int revoke(String email) {
		return uDao.revoke(email);
	}

	@Override
	public List<User> search(SearchCondition condition) {
		return uDao.search(condition);
	}

	@Override
	public int count(SearchCondition condition) {
		return uDao.count(condition);
	}
}
