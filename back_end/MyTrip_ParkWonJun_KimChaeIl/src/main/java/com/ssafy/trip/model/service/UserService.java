package com.ssafy.trip.model.service;

import java.util.List;

import com.ssafy.trip.model.dto.SearchCondition;
import com.ssafy.trip.model.dto.User;

public interface UserService {
	int registUser(User user);

	int update(User user);

	int delete(int uid);
	
	User selectByNickName(String nickName);
	
	User select(String email);

	User selectDetailWithBoard(String email);
	
	User login(String email, String password);

	void updateProfile(String email, byte[] profile);

	void updateRefreshToken(String email, String refreshToken);

	int grant(String email);
	
	int revoke(String email);
	
	List<User> search(SearchCondition condition);
	
	int count(SearchCondition condition);
}
