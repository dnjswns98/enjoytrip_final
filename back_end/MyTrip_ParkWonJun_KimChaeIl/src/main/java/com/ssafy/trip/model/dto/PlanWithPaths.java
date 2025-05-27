package com.ssafy.trip.model.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PlanWithPaths {
	private int id;
	private int userUid;
	private String desc;
	private String createDateTime;
	private String modifyDateTime;
	private String title;
	private List<Path> paths;
	
	@JsonProperty("isPlanDirty")
	private Boolean isPlanDirty;
	@JsonProperty("isPathsDirty")
	private Boolean isPathsDirty;

}
