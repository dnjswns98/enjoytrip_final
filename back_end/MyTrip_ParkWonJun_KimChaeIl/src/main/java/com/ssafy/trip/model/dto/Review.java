package com.ssafy.trip.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Review {
	private int id;
	private int userId;
	private int boardId;
	private String content;
	private String createDateTime;
	private String modifyDateTime;
	private String userName;
}	
