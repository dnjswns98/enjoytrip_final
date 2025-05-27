package com.ssafy.trip.restcontroller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ssafy.trip.model.dto.Review;
import com.ssafy.trip.model.dto.SearchCondition;
import com.ssafy.trip.model.dto.User;
import com.ssafy.trip.model.service.ReviewService;
import com.ssafy.trip.security.dto.CustomUserDetails;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/v1/reviews")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "ReviewRestController", description = "댓글 관리를 위한 기능 제공")
public class ReviewRestController implements RestControllerHelper {
	private final ReviewService rService;

	private User getLoginUser() {
		return ((CustomUserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUser();
	}

	@GetMapping("/{boardId}")
	@Operation(summary = "댓글 목록 조회", description = "특정 게시글에 달린 댓글 목록 조회")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "댓글 목록 조회 성공"),
			@ApiResponse(responseCode = "204", description = "조회는 성공했으나 댓글이 없음"),
			@ApiResponse(responseCode = "500", description = "댓글 목록 조회 실패"), })
	public ResponseEntity<?> select(@PathVariable Integer boardId, @RequestParam(defaultValue = "1") int page) {
		try {
			SearchCondition condition = new SearchCondition("board_id", boardId.toString(), page);
			List<Review> result = rService.select(condition);
			int totalCount = rService.count(condition);
			int totalPages = (int) Math.ceil((double) totalCount / condition.getItemsPerPage());
			if (result == null || result.isEmpty()) {
				return handleSuccess(Map.of("result", result, "totalPages", totalPages, "totalCount", totalCount),
						HttpStatus.NO_CONTENT);
			}
			return handleSuccess(Map.of("result", result, "totalPages", totalPages, "totalCount", totalCount));
		} catch (Exception e) {
			return handleFail(e);
		}
	}

	@GetMapping("/me")
	@Operation(summary = "내가 작성한 댓글 목록 조회", description = "내가 작성한 댓글에 달린 댓글 목록 조회")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "댓글 목록 조회 성공"),
			@ApiResponse(responseCode = "204", description = "조회는 성공했으나 댓글이 없음"),
			@ApiResponse(responseCode = "500", description = "댓글 목록 조회 실패"), })
	public ResponseEntity<?> selectByUid(@RequestParam(defaultValue = "1") int page) {
		try {
			Integer uid = getLoginUser().getUid();
			SearchCondition condition = new SearchCondition("user_uid", uid.toString(), page);
			List<Review> result = rService.select(condition);
			int totalCount = rService.count(condition);
			int totalPages = (int) Math.ceil((double) totalCount / condition.getItemsPerPage());
			if (result == null || result.isEmpty()) {
				return handleSuccess(Map.of("result", result, "totalPages", totalPages, "totalCount", totalCount),
						HttpStatus.NO_CONTENT);
			}
			return handleSuccess(Map.of("result", result, "totalPages", totalPages, "totalCount", totalCount));
		} catch (Exception e) {
			return handleFail(e);
		}
	}

	@PostMapping("/{boardId}")
	@Operation(summary = "댓글 작성", description = "댓글을 추가한다.")
	@ApiResponses({ @ApiResponse(responseCode = "201", description = "댓글 생성 성공"),
			@ApiResponse(responseCode = "500", description = "댓글 생성 실패"), })
	public ResponseEntity<?> insert(@PathVariable int boardId,@RequestBody Review review) {
		try {
			review.setBoardId(boardId);
			int uid = getLoginUser().getUid();
			review.setUserId(uid);
			int result = rService.insert(review);
			return handleSuccess(Map.of("result", result));
		} catch (Exception e) {
			return handleFail(e);
		}
	}
	
	@PutMapping("/{reviewId}")
	@Operation(summary = "댓글 수정", description = "댓글을 수정한다.")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "댓글 수정 성공"),
		@ApiResponse(responseCode = "403", description = "접근 권한 없음"),
		@ApiResponse(responseCode = "500", description = "댓글 수정 실패"), })
	public ResponseEntity<?> update(@PathVariable int reviewId, @RequestBody Review review) {
		try {
			Review origin = rService.selectById(reviewId);
			int uid = getLoginUser().getUid();
			if(uid!=origin.getUserId()) {
				return handleFail(new RuntimeException("접근 권한이 없습니다"), HttpStatus.FORBIDDEN);
			}
			review.setId(reviewId);
			review.setUserId(uid);
			review.setBoardId(origin.getBoardId());
			int result = rService.update(review);
			return handleSuccess(Map.of("result", result));
		} catch (Exception e) {
			return handleFail(e);
		}
	}
	
	@DeleteMapping("/{reviewId}")
	@Operation(summary = "댓글 삭제", description = "댓글을 삭제한다.")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "댓글 삭제 성공"),
		@ApiResponse(responseCode = "403", description = "접근 권한 없음"),
		@ApiResponse(responseCode = "500", description = "댓글 삭제 실패"), })
	public ResponseEntity<?> delete(@PathVariable int reviewId) {
		try {
			Review origin = rService.selectById(reviewId);
			int uid = getLoginUser().getUid();
			if(uid!=origin.getUserId()) {
				return handleFail(new RuntimeException("접근 권한이 없습니다"), HttpStatus.FORBIDDEN);
			}
			int result = rService.delete(reviewId);
			return handleSuccess(Map.of("result", result));
		} catch (Exception e) {
			return handleFail(e);
		}
	}
}
