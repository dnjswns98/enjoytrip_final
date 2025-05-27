package com.ssafy.trip.restcontroller;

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

import com.ssafy.trip.model.dto.Notice;
import com.ssafy.trip.model.dto.SearchCondition;
import com.ssafy.trip.model.service.NoticeService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/v1/notices")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "NoticeRestController", description = "공지사항 기능 제공")
public class NoticeRestController implements RestControllerHelper {
	private final NoticeService nService;

	@PostMapping
	@Operation(summary = "공지사항 등록", description = "공지사항 등록을 처리한다.")
	@ApiResponses({ @ApiResponse(responseCode = "201", description = "공지사항 등록 성공"),
			@ApiResponse(responseCode = "500", description = "공지사항 등록 실패"), })
	public ResponseEntity<?> insert(@RequestBody Notice notice) {
		try {
			int result = nService.insert(notice);
			return handleSuccess(Map.of("result", result), HttpStatus.CREATED);
		} catch (Exception e) {
			return handleFail(e);
		}
	}

	@PutMapping("/{id}")
	@Operation(summary = "공지사항 수정", description = "공지사항 수정을 처리한다.")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "공지사항 수정 성공"),
			@ApiResponse(responseCode = "500", description = "공지사항 수정 실패"), })
	public ResponseEntity<?> boardModify(@PathVariable int id, @RequestBody Notice notice) {
		try {
			notice.setId(id);
			int result = nService.update(notice);
			return handleSuccess(Map.of("result", result));
		} catch (DataAccessException e) {
			return handleFail(e);
		}
	}

	@DeleteMapping("/{id}")
	@Operation(summary = "공지사항 삭제", description = "공지사항 삭제를 처리한다.")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "공지사항 삭제 성공"),
			@ApiResponse(responseCode = "500", description = "공지사항 삭제 실패"), })
	public ResponseEntity<?> delete(@PathVariable int id) {
		try {
			int result = nService.delete(id);
			return handleSuccess(Map.of("result", result));
		} catch (DataAccessException e) {
			return handleFail(e);
		}
	}

//	@GetMapping
//	@Operation(summary = "공지사항 목록 조회", description = "공지사항 목록을 반환한다.")
//	@ApiResponses({ @ApiResponse(responseCode = "200", description = "공지사항 목록 조회 성공"),
//			@ApiResponse(responseCode = "204", description = "조회는 성공했으나 게시판이 없음"),
//			@ApiResponse(responseCode = "500", description = "공지사항 목록 조회 실패"), })
//	public ResponseEntity<?> select() {
//		try {
//			List<Notice> result = nService.select();
//			if (result == null || result.size() == 0) {
//				return handleSuccess(Map.of("result", result), HttpStatus.NO_CONTENT);
//			}
//			return handleSuccess(Map.of("result", result));
//		} catch (Exception e) {
//			return handleFail(e);
//		}
//	}

	@GetMapping
	@Operation(summary = "공지사항 목록 조회", description = "공지사항 목록을 반환한다. 쿼리 예시: ?title=검색어&page=2")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "공지사항 목록 조회 성공"),
			@ApiResponse(responseCode = "204", description = "조회는 성공했으나 게시판이 없음"),
			@ApiResponse(responseCode = "500", description = "공지사항 목록 조회 실패"), })
	public ResponseEntity<?> select(@RequestParam(required = false) String title,
			@RequestParam(defaultValue = "1") int page) {
		try {
			SearchCondition condition = new SearchCondition("title", title, page);
			List<Notice> result = nService.select(condition);
			int totalCount = nService.count(condition);
			int totalPages = (int) Math.ceil(totalCount / (double) condition.getItemsPerPage());

			if (result == null || result.isEmpty()) {
				return handleSuccess(Map.of("result", result, "totalCount", totalCount, "totalPages", totalPages),
						HttpStatus.NO_CONTENT);
			}
			return handleSuccess(Map.of("result", result, "totalCount", totalCount, "totalPages", totalPages));
		} catch (Exception e) {
			return handleFail(e);
		}
	}

	@GetMapping("/{id}")
	@Operation(summary = "공지사항 상세 조회", description = "공지사항의 상세 정보를 반환한다.")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "공지사항 조회 성공"),
			@ApiResponse(responseCode = "204", description = "조회는 성공했으나 공지사항이 없음"),
			@ApiResponse(responseCode = "500", description = "공지사항 조회 실패"), })
	public ResponseEntity<?> selectDetail(@PathVariable Integer id) {
		try {
			Notice result = nService.selectDetail(id);
			if (result == null)
				return handleSuccess(Map.of("result", result), HttpStatus.NO_CONTENT);
			return handleSuccess(Map.of("result", result));
		} catch (DataAccessException e) {
			return handleFail(e);
		}
	}
}
