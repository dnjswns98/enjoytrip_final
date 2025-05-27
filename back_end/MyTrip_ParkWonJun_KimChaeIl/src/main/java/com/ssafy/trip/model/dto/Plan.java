package com.ssafy.trip.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Plan {
	private int id;
	private int userUid;
	private String desc;
	private String createDateTime;
	private String modifyDateTime;
	private String title;
}
