package com.ssafy.trip.restcontroller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ssafy.trip.model.dto.ContentType;
import com.ssafy.trip.model.service.ContentTypeService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/contenttypes")
@Tag(name="ContentTypeRestContoller", description = "컨텐츠타입 조회 기능 제공")
public class ContentTypeRestController implements RestControllerHelper {
	private final ContentTypeService ctService;
	
	@GetMapping
	@Operation(summary = "컨텐츠타입 목록 조회")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "컨텐츠타입 목록 조회 성공"),
			@ApiResponse(responseCode = "500", description = "컨텐츠타입 목록 조회 실패"), })
	public ResponseEntity<?> select(){
		try {
			List<ContentType> result = ctService.select();
			return handleSuccess(Map.of("result",result));
		}catch(Exception e) {
			return handleFail(e);
		}
	}
}
