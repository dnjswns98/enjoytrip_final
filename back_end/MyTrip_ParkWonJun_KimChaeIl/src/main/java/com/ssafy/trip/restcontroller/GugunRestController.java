package com.ssafy.trip.restcontroller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ssafy.trip.model.dto.Gugun;
import com.ssafy.trip.model.service.GugunService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/v1/guguns")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "GugunRestController", description = "구군 조회 기능 제공")
public class GugunRestController implements RestControllerHelper {
	private final GugunService gService;
	
	@GetMapping("/{sidoCode}")
    @Operation(summary = "구군 조회", description = "구군에 포함된 모든 정보를 반환한다.")
    @ApiResponses({ @ApiResponse(responseCode = "200", description = "구군 조회 성공"),
            @ApiResponse(responseCode = "500", description = "구군 조회 실패"), })
    public ResponseEntity<?> boardList(@PathVariable Integer sidoCode) {
        try {
			List<Gugun> gugunList = gService.select(sidoCode);
			return handleSuccess(Map.of("result", gugunList));
		} catch (Exception e) {
			return handleFail(e);
		}
    }
}
