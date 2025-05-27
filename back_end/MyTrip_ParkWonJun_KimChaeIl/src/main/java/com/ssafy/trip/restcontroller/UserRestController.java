package com.ssafy.trip.restcontroller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.ssafy.trip.model.dto.Attraction;
import com.ssafy.trip.model.dto.Board;
import com.ssafy.trip.model.dto.SearchCondition;
import com.ssafy.trip.model.dto.User;
import com.ssafy.trip.model.service.BoardService;
import com.ssafy.trip.model.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.util.Base64;
import java.util.List;
import java.util.Map;

import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "UserRestController", description = "회원 관리를 위한 기능 제공")
public class UserRestController implements RestControllerHelper {
	private final UserService uService;

	@PostMapping
	@Operation(summary = "회원 가입", description = "회원 가입을 처리한다. 회원 정보는 json 문자열로 전달받는다.")
	@ApiResponses({ @ApiResponse(responseCode = "201", description = "회원 가입 성공"),
			@ApiResponse(responseCode = "500", description = "회원 가입 실패(서버오류)"), })
	public ResponseEntity<?> registUser(@RequestBody User user) {
		try {
			uService.registUser(user);
			return handleSuccess(Map.of("user", user), HttpStatus.CREATED);
		} catch (Exception e) {
			return handleFail(e);
		}
	}

	@GetMapping("/detail/{email}")
	@Operation(summary = "회원 상세 조회", description = "게시판을 포함한 회원의 상세 정보를 반환한다.")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "회원 정보 조회 성공"),
			@ApiResponse(responseCode = "204", description = "조회는 성공했으나 회원 정보가 없음"),
			@ApiResponse(responseCode = "500", description = "회원 정보 조회 실패"), })
	private ResponseEntity<?> userDetailWithBoard(@PathVariable String email) {
		try {
			User user = uService.selectDetailWithBoard(email);
			if (user == null) {
				return handleSuccess(Map.of("result", email), HttpStatus.NO_CONTENT);
			} else {
				return handleSuccess(Map.of("result", user));
			}

		} catch (DataAccessException e) {
			return handleFail(e);
		}
	}

	@GetMapping("/{email}")
	@Operation(summary = "회원 조회", description = "회원의 정보를 반환한다.")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "회원 정보 조회 성공"),
			@ApiResponse(responseCode = "204", description = "조회는 성공했으나 회원 정보가 없음"),
			@ApiResponse(responseCode = "500", description = "회원 정보 조회 실패"), })
	private ResponseEntity<?> userDetail(@PathVariable String email) {
		try {
			User user = uService.select(email);
			if (user == null) {
				return handleSuccess(Map.of("result", email), HttpStatus.NO_CONTENT);
			} else {
				return handleSuccess(Map.of("result", user));
			}

		} catch (DataAccessException e) {
			return handleFail(e);
		}
	}

	@PutMapping
	@Operation(summary = "회원 정보 수정")
	private ResponseEntity<?> userModify(@RequestBody User user) {
		try {
			uService.update(user);
			return handleSuccess(Map.of("result", user));
		} catch (DataAccessException e) {
			return handleFail(e);
		}
	}

	@DeleteMapping("/{uid}")
	@Operation(summary = "회원 삭제")
	private ResponseEntity<?> userDelete(@PathVariable Integer uid) {
		try {
			uService.delete(uid);
			return handleSuccess(Map.of("result", uid));
		} catch (DataAccessException e) {
			return handleFail(e);
		}
	}

	@Operation(summary = "회원의 profile 변경", description = "회원의 profile을 수정하고 base64 인코딩 정보로 반환한다.")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "회원 profile 수정 성공"),
			@ApiResponse(responseCode = "500", description = "회원 profile 수정 실패"), })
	@PatchMapping("/{email}/profile")
	private ResponseEntity<?> profileAjax(@RequestParam MultipartFile file, @PathVariable String email) {
		try {
			uService.updateProfile(email, file.getBytes());
			return handleSuccess(Map.of("img", Base64.getEncoder().encodeToString(file.getBytes())));
		} catch (DataAccessException | IOException e) {
			return handleFail(e);
		}
	}

	@PatchMapping("/grant/{email}")
	@Operation(summary = "관리자 권한 부여", description = "특정 회원에게 관리자 권한을 부여한다.")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "회원에게 권한 부여 성공"),
			@ApiResponse(responseCode = "403", description = "권한 없음"),
			@ApiResponse(responseCode = "500", description = "회원에게 권한 부여 실패"), })
	public ResponseEntity<?> grant(@PathVariable String email) {
		try {
			int result = uService.grant(email);
			return handleSuccess(Map.of("result", result));
		} catch (Exception e) {
			return handleFail(e);
		}
	}

	@PatchMapping("/revoke/{email}")
	@Operation(summary = "관리자 권한 제거", description = "특정 회원의 관리자 권한을 제거한다.")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "회원 권한 제서 성공"),
		@ApiResponse(responseCode = "403", description = "권한 없음"),
		@ApiResponse(responseCode = "500", description = "회원 권한 제거 실패"), })
	public ResponseEntity<?> revoke(@PathVariable String email) {
		try {
			int result = uService.revoke(email);
			return handleSuccess(Map.of("result", result));
		} catch (Exception e) {
			return handleFail(e);
		}
	}
	
	@GetMapping("/search")
	@Operation(summary = "email을 이용한 유저 목록 조회", description = "쿼리 예시: ?email=검색어&page=2")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "유저 목록 조회 성공"),
			@ApiResponse(responseCode = "204", description = "조회는 성공했으나 유저 정보가 없음"),
			@ApiResponse(responseCode = "403", description = "권한 없음"),
			@ApiResponse(responseCode = "500", description = "유저 목록 조회 실패"), })
	public ResponseEntity<?> search(@RequestParam(required = false) String email, @RequestParam(defaultValue = "1") int page) {
		try {
			SearchCondition condition = new SearchCondition("email", email, page);
			List<User> result = uService.search(condition);
			int totalCount = uService.count(condition);
			int totalPages = (int) Math.ceil((double) totalCount / condition.getItemsPerPage());
			if (result == null || result.isEmpty()) {
				return handleSuccess(Map.of("result", result, "totalPages", totalPages, "totalCount", totalCount),
						HttpStatus.NO_CONTENT);
			} else {
				return handleSuccess(Map.of("result", result, "totalPages", totalPages, "totalCount", totalCount));
			}
		} catch (Exception e) {
			return handleFail(e);
		}
	}
	
//  @PostMapping("/{email}/addresses")
//  @Operation(summary = "회원의 주소 추가", description = "회원의 주소 정보를 추가하고 전체 주소 목록을 반환한다.")
//  @ApiResponses({ @ApiResponse(responseCode = "200", description = "주소 추가 성공"),
//          @ApiResponse(responseCode = "500", description = "주소 추가 실패"), })
//  private ResponseEntity<?> addressInsert(@RequestBody Address addr, @PathVariable String email) {
//      try {
//          aService.registAddress(addr);
//          Member member = mService.selectDetail(email);
//          return handleSuccess(Map.of("result", member.getAddresses()));
//      } catch (DataAccessException e) {
//          return handleFail(e);
//      }
//  }

//  @DeleteMapping("/{email}/addresses/{ano}")
//  @Operation(summary = "회원의 주소 삭제", description = "회원의 주소 정보를 삭제하고 전체 주소 목록을 반환한다.")
//  @ApiResponses({ @ApiResponse(responseCode = "200", description = "주소 삭제 성공"),
//          @ApiResponse(responseCode = "500", description = "주소 삭제 실패"), })
//  private ResponseEntity<?> addressDelete(@PathVariable int ano, @PathVariable String email) {
//      try {
//          aService.deleteAddress(ano);
//          Member member = mService.selectDetail(email);
//          return handleSuccess(Map.of("result", member.getAddresses()));
//      } catch (DataAccessException e) {
//          return handleFail(e);
//      }
//  }

//  @GetMapping
//  @Operation(summary = "회원 목록 조회", description = "모든 회원의 정보를 반환한다.")
//  @ApiResponses({ @ApiResponse(responseCode = "200", description = "회원 목록 조회 성공"),
//          @ApiResponse(responseCode = "500", description = "회원 목록 조회 실패"), })
//  private ResponseEntity<?> userList(@ModelAttribute SearchCondition condition, Model model) {
//      try {
//          System.out.println(condition);
//          Page<Member> page = mService.search(condition);
//          return handleSuccess(Map.of("result", page));
//      } catch (DataAccessException e) {
//          return handleFail(e);
//      }
//  }
}
