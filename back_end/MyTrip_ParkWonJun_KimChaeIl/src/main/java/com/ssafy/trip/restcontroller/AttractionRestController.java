package com.ssafy.trip.restcontroller;

import java.util.Collections;
import java.util.List;
import java.util.Map;

import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ssafy.trip.model.dto.Attraction;
import com.ssafy.trip.model.dto.Board;
import com.ssafy.trip.model.dto.SearchCondition;
import com.ssafy.trip.model.service.AttractionService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/attractions")
@Tag(name = "AttractionRestController", description = "관광지 조회 기능 제공")
public class AttractionRestController implements RestControllerHelper {
	private final AttractionService aService;

	@GetMapping("/list/{sido}/{gugun}/{contentType}")
	@Operation(summary = "시도코드, 구군코드, 콘텐츠타입을 이용한 관광지 조회")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "관광지 정보 조회 성공"),
			@ApiResponse(responseCode = "204", description = "조회는 성공했으나 관광지 정보가 없음"),
			@ApiResponse(responseCode = "500", description = "관광지 정보 조회 실패"), })
	public ResponseEntity<?> select(@PathVariable int sido, @PathVariable int gugun, @PathVariable int contentType,
			@RequestParam(required = false) String title) {
		try {
			SearchCondition condition = new SearchCondition("title", title, 1);
			List<Attraction> attractions = aService.select(sido, gugun, contentType, condition);
			if (attractions == null || attractions.isEmpty()) {
				return handleSuccess(Map.of("result", attractions), HttpStatus.NO_CONTENT);
			} else {
				return handleSuccess(Map.of("result", attractions));
			}
		} catch (Exception e) {
			return handleFail(e);
		}
	}

	@GetMapping("/list/{sido}/{gugun}/{contentType}/search")
	@Operation(summary = "시도코드, 구군코드, 콘텐츠타입, title 검색어를 이용한 관광지 목록 조회", description = "쿼리 예시 :?title=검색어&page=2")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "관광지 목록 조회 성공"),
			@ApiResponse(responseCode = "204", description = "조회는 성공했으나 관광지 정보가 없음"),
			@ApiResponse(responseCode = "500", description = "관광지 목록 조회 실패"), })
	public ResponseEntity<?> search(@PathVariable int sido, @PathVariable int gugun, @PathVariable int contentType,
			@RequestParam(required = false) String title, @RequestParam(defaultValue = "1") int page) {
		try {
			SearchCondition condition = new SearchCondition("title", title, page);
			condition.setItemsPerPage(12);
			List<Attraction> attractions = aService.search(sido, gugun, contentType, condition);
			int totalCount = aService.count(sido, gugun, contentType, condition);
			int totalPages = (int) Math.ceil((double) totalCount / condition.getItemsPerPage());
			if (attractions == null || attractions.isEmpty()) {
				return handleSuccess(Map.of("result", attractions, "totalPages", totalPages, "totalCount", totalCount),
						HttpStatus.NO_CONTENT);
			} else {
				return handleSuccess(Map.of("result", attractions, "totalPages", totalPages, "totalCount", totalCount));
			}
		} catch (Exception e) {
			return handleFail(e);
		}
	}

	@GetMapping("/detail/{no}")
	@Operation(summary = "관광지 상세 조회")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "관광지 정보 조회 성공"),
			@ApiResponse(responseCode = "204", description = "조회는 성공했으나 관광지 정보가 없음"),
			@ApiResponse(responseCode = "500", description = "관광지 정보 조회 실패"), })
	public ResponseEntity<?> select(@PathVariable int no) {
		try {
			Attraction attraction = aService.selectDetail(no);
			int maleCount = aService.getMaleCount(no);
			int femaleCount = aService.getFemaleCount(no);
			if (attraction == null) {
				return handleSuccess(Map.of("result", no), HttpStatus.NO_CONTENT);
			} else {
				return handleSuccess(Map.of("result", attraction, "maleCount", maleCount, "femaleCount", femaleCount));
			}
		} catch (Exception e) {
			return handleFail(e);
		}
	}

	@PostMapping
	@Operation(summary = "관광지 등록")
	@ApiResponses({ @ApiResponse(responseCode = "201", description = "관광지 등록 성공"),
			@ApiResponse(responseCode = "500", description = "관광지 등록 실패(서버오류)"), })
	public ResponseEntity<?> insert(@RequestBody Attraction attraction) {
		try {
			aService.insert(attraction);
			return handleSuccess(Map.of("attraction", attraction), HttpStatus.CREATED);
		} catch (Exception e) {
			return handleFail(e);
		}
	}

	@PutMapping
	@Operation(summary = "관광지 수정")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "관광지 수정 성공"),
			@ApiResponse(responseCode = "500", description = "관광지 수정 실패(서버오류)"), })
	public ResponseEntity<?> update(@RequestBody Attraction attraction) {
		try {
			aService.update(attraction);
			return handleSuccess(Map.of("result", attraction));
		} catch (DataAccessException e) {
			return handleFail(e);
		}
	}

	@DeleteMapping("/{no}")
	public ResponseEntity<?> delete(@PathVariable Integer no) {
		try {
			aService.delete(no);
			return handleSuccess(Map.of("result", no));
		} catch (DataAccessException e) {
			return handleFail(e);
		}
	}
}
