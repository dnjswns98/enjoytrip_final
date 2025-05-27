package com.ssafy.trip.ai.controller;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ssafy.trip.ai.dto.PlaceDto;
import com.ssafy.trip.ai.dto.RecommendationRequest;
import com.ssafy.trip.ai.service.AiChatService;
import com.ssafy.trip.restcontroller.RestControllerHelper;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/ai")
@RequiredArgsConstructor
public class AIChatController implements RestControllerHelper {

    private final AiChatService aiChatService;

    @PostMapping("/recommend")
    @Operation(summary = "ai기반 관광지 추천")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "추천 성공"),
        @ApiResponse(responseCode = "500", description = "추천 실패"),
    })
    public ResponseEntity<?> recommendPlace(@RequestBody RecommendationRequest request) {
        try {
            String prompt = String.format(
                "오늘은 %s입니다.%n%n" +
                "사용자가 원하는 조건은 다음과 같습니다:%n" +
                "- 지역: %s%n" +
                "- 목적: %s%n" +
                "- 장소유형: %s%n%n" +
                "위 조건에 맞는 장소를 1~3개 추천해주세요.%n%n" +
                "각 장소는 다음 형식의 JSON 배열로 응답해주세요:%n" +
                "[%n" +
                "  {%n" +
                "    \"name\": \"장소 이름\",%n" +
                "    \"description\": \"장소에 대한 설명\",%n" +
                "    \"address\": \"장소 주소\",%n" +
                "    \"latitude\": \"위도\",%n" +
                "    \"longitude\": \"경도\"%n" +
                "  }%n" +
                "]%n%n" +
                "모든 장소는 실제로 존재하는 장소여야 합니다.%n" +
                "존재하지 않는 장소를 창작해서 추천하지 마세요.%n" +
                "정확한 정보를 제공할 수 없는 경우 \"정보 부족\"이라고 표시해주세요.%n" +
                "JSON 이외의 다른 텍스트는 포함하지 마세요.%n" +
                "응답은 한국어로 작성해주세요.",
                LocalDateTime.now().toLocalDate(),
                request.getRegion(), request.getPurpose(), request.getType()
            );

            String aiResponse = aiChatService.chat(prompt);

            // 문자열 JSON을 객체 리스트로 파싱
            ObjectMapper objectMapper = new ObjectMapper();
            List<PlaceDto> places = objectMapper.readValue(aiResponse, new TypeReference<>() {});

            return handleSuccess(Map.of("places", places));
        } catch (Exception e) {
            return handleFail(e);
        }
    }

}