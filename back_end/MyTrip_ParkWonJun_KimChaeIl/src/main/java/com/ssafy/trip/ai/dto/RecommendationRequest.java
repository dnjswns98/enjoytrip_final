package com.ssafy.trip.ai.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RecommendationRequest {
    private String region;   // 지역 예: 서울, 부산
    private String purpose;  // 목적 예: 힐링, 사진 찍기 좋은 곳
    private String type;     // 장소유형 예: 관광지, 카페, 식당
}
