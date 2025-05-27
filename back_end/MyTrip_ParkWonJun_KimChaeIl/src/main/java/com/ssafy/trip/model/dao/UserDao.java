package com.ssafy.trip.model.dao;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.ssafy.trip.model.dto.SearchCondition;
import com.ssafy.trip.model.dto.User;

@Mapper
public interface UserDao {
	public int insert(User user);
	
	public int update(User user);
	
	public int delete(int uid);
	
	public int updateProfile(String email, byte[] profile);
	
	User selectDetailWithBoard(String email);
	
	User select(String email);
	
	User selectByNickName(String nickName);
	
	public int grant(String email);
	
	public int revoke(String email);
	
	public List<User> search(SearchCondition condition);
	
	public int count(SearchCondition condition);
}
