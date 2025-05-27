package com.ssafy.trip.restcontroller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ssafy.trip.model.dto.Attraction;
import com.ssafy.trip.model.dto.Sido;
import com.ssafy.trip.model.service.SidoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/sidos")
@Tag(name = "AttractionRestController", description = "시도 조회 기능 제공")
public class SidoRestController implements RestControllerHelper {

	private final SidoService sService;

	@GetMapping("/list")
	@Operation(summary = "시도 목록 조회")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "시도 목록 조회 성공"),
			@ApiResponse(responseCode = "500", description = "시도 목록 조회 실패"), })
	public ResponseEntity<?> select() {
		try {
			List<Sido> sidos = sService.selectAll();
			if (sidos == null || sidos.size() == 0) {
				return handleSuccess(Map.of("result", 0), HttpStatus.NO_CONTENT);
			} else {
				return handleSuccess(Map.of("result", sidos));
			}
		} catch (Exception e) {
			return handleFail(e);
		}
	}
}
