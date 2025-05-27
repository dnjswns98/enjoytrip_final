package com.ssafy.trip.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Attraction {
	private int no;
	private Integer contentId;
	private String title;
	private Integer contentTypeId;
	private Integer areaCode;
	private Integer siGunGuCode;
	private String firstImage1;
	private String firstImage2;
	private Integer mapLevel;
	private Double latitude;
	private Double longitude;
	private String tel;
	private String addr1;
	private String addr2;
	private String homepage;
	private String overview;
	private Integer isHotPlace;
}
