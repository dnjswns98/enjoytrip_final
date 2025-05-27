package com.ssafy.trip.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Path {
	private int id;
	private int planId;
	private int order;
	private int attractionsNo;
	private String attractionsTitle;
	private String desc;
}
