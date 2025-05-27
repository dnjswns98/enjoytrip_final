package com.ssafy.trip.restcontroller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ssafy.trip.model.dto.Board;
import com.ssafy.trip.model.dto.SearchCondition;
import com.ssafy.trip.model.dto.User;
import com.ssafy.trip.model.service.BoardService;
import com.ssafy.trip.security.dto.CustomUserDetails;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.Map;

import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/v1/boards")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "BoardRestController", description = "게시판 기능 제공")
public class BoardRestController implements RestControllerHelper {
	private final BoardService bService;

	private User getLoginUser() {
		return ((CustomUserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUser();
	}

	@PostMapping
	@Operation(summary = "게시판 등록", description = "게시판 등록을 처리한다. 게시판 정보는 json 문자열로 전달받는다.")
	@ApiResponses({ @ApiResponse(responseCode = "201", description = "게시판 등록 성공"),
			@ApiResponse(responseCode = "500", description = "게시판 등록 실패(서버오류)"), })
	public ResponseEntity<?> registBoard(@RequestBody Board board) {
		board.setUserId(getLoginUser().getUid());
		try {
			bService.registBoard(board);
			return handleSuccess(Map.of("board", board), HttpStatus.CREATED);
		} catch (Exception e) {
			return handleFail(e);
		}
	}

	@PutMapping
	@Operation(summary = "게시판 수정")
	public ResponseEntity<?> boardModify(@RequestBody Board board) {
		board.setUserId(getLoginUser().getUid());
		try {
			bService.update(board);
			return handleSuccess(Map.of("result", board));
		} catch (DataAccessException e) {
			return handleFail(e);
		}
	}

	@DeleteMapping("/{id}")
	@Operation(summary = "게시판 삭제")
	public ResponseEntity<?> boardDelete(@PathVariable Integer id) {
		try {
			bService.delete(id);
			return handleSuccess(Map.of("result", id));
		} catch (DataAccessException e) {
			return handleFail(e);
		}
	}

	@DeleteMapping("/uid/{uid}")
	@Operation(summary = "uid로 게시판 삭제")
	public ResponseEntity<?> boardDeleteByUid(@PathVariable Integer uid) {
		try {
			bService.deleteByUid(uid);
			return handleSuccess(Map.of("result", uid));
		} catch (DataAccessException e) {
			return handleFail(e);
		}
	}

	@GetMapping("/{id}")
	@Operation(summary = "게시판 상세 조회", description = "주소를 포함한 게시판의 상세 정보를 반환한다.")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "게시판 조회 성공"),
			@ApiResponse(responseCode = "204", description = "조회는 성공했으나 게시판이 없음"),
			@ApiResponse(responseCode = "500", description = "게시판 조회 실패"), })
	public ResponseEntity<?> boardDetail(@PathVariable Integer id) {
		try {
			Board board = bService.select(id);
			if (board == null) {
				return handleSuccess(Map.of("result", id), HttpStatus.NO_CONTENT);
			} else {
				return handleSuccess(Map.of("result", board));
			}
		} catch (DataAccessException e) {
			return handleFail(e);
		}
	}

//	@GetMapping
//	@Operation(summary = "게시판 목록 조회", description = "모든 게시판의 정보를 반환한다.")
//	@ApiResponses({ @ApiResponse(responseCode = "200", description = "게시판 목록 조회 성공"),
//			@ApiResponse(responseCode = "500", description = "게시판 목록 조회 실패"), })
//	public ResponseEntity<?> boardList() {
//		try {
//			List<Board> boardList = bService.selectAll();
//			return handleSuccess(Map.of("result", boardList));
//		} catch (Exception e) {
//			return handleFail(e);
//		}
//	}

	@GetMapping
	@Operation(summary = "게시판 목록 조회", description = "모든 게시판의 정보를 반환한다.\n쿼리 예시: ?categoryId=2&key=userName&word=홍길동&page=3")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "게시판 목록 조회 성공"),
			@ApiResponse(responseCode = "204", description = "조회는 성공했으나 게시판이 없음"),
			@ApiResponse(responseCode = "500", description = "게시판 목록 조회 실패"), })
	public ResponseEntity<?> searchBoards(@RequestParam(required = false) Integer categoryId,
			@RequestParam(required = false) String key, @RequestParam(required = false) String word,
			@RequestParam(defaultValue = "1") int page) {
		try {
			SearchCondition condition = new SearchCondition(key, word, page);
			List<Board> results = bService.search(categoryId, condition);
			int totalCount = bService.count(categoryId, condition); // 전체 개수
			int totalPages = (int) Math.ceil((double) totalCount / condition.getItemsPerPage());
			if (totalCount == 0)
				return handleSuccess(Map.of("result", results, "totalPages", totalPages, "totalCount", totalCount),
						HttpStatus.NO_CONTENT);
			return handleSuccess(Map.of("result", results, "totalPages", totalPages, "totalCount", totalCount));
		} catch (Exception e) {
			return handleFail(e);
		}
	}

	@GetMapping("/me")
	@Operation(summary = "내가 작성한 게시판 목록 조회", description = "내가 작성한 최근 6개의 게시판의 정보를 반환한다.")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "게시판 목록 조회 성공"),
			@ApiResponse(responseCode = "204", description = "조회는 성공했으나 게시판이 없음"),
			@ApiResponse(responseCode = "500", description = "게시판 목록 조회 실패"), })
	public ResponseEntity<?> selectByUid() {
		try {
			int uid = getLoginUser().getUid();
		List<Board> result = bService.selectByUid(uid);
			if (result == null && result.isEmpty()) {
				return handleSuccess(Map.of("result", result), HttpStatus.NO_CONTENT);
			}
			return handleSuccess(Map.of("result", result));
		} catch (

		Exception e) {
			return handleFail(e);
		}
	}
}
