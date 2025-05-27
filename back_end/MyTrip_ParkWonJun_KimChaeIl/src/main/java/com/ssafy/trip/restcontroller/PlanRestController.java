package com.ssafy.trip.restcontroller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ssafy.trip.model.dto.Plan;
import com.ssafy.trip.model.dto.PlanWithPaths;
import com.ssafy.trip.model.dto.User;
import com.ssafy.trip.model.service.PlanService;
import com.ssafy.trip.security.dto.CustomUserDetails;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/v1/plans/me")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "PlanRestController", description = "여행 계획 관리를 위한 기능 제공")
public class PlanRestController implements RestControllerHelper {
	private final PlanService pService;

	private User getLoginUser() {
	    return ((CustomUserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUser();
	}

	
	@GetMapping
	@Operation(summary = "로그인한 회원의 계획 조회", description = "로그인한 회원의 계획 리스트를 반환한다.")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "정보 조회 성공"),
			@ApiResponse(responseCode = "500", description = "정보 조회 실패"), })
	public ResponseEntity<?> select() {
		try {
			String email = SecurityContextHolder.getContext().getAuthentication().getName();
			List<Plan> planList = pService.select(email);
			return handleSuccess(Map.of("result", planList));
		} catch (Exception e) {
			return handleFail(e);
		}
	}

	@GetMapping("/{planId}")
	@Operation(summary = "계획 상세 조회", description = "계획의 상제 정보(계획의 경로 포함)를 반환한다.")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "정보 조회 성공"),
			@ApiResponse(responseCode = "403", description = "접근 권한 없음"),
			@ApiResponse(responseCode = "500", description = "정보 조회 실패"), })
	public ResponseEntity<?> selectDetail(@PathVariable int planId) {
		try {
			int uid = getLoginUser().getUid();
			PlanWithPaths planDetail = pService.selectDetail(planId);
			if (uid != planDetail.getUserUid()) {
				return handleFail(new RuntimeException("접근 권한이 없습니다"), HttpStatus.FORBIDDEN);
			}
			return handleSuccess(Map.of("result", planDetail));
		} catch (Exception e) {
			return handleFail(e);
		}
	}

	@PostMapping
	@Operation(summary = "계획 추가", description = "새 계획을 추가하고 생성된 계획의 상세 정보를 반환한다.")
	@ApiResponses({ @ApiResponse(responseCode = "201", description = "계획 생성 성공"),
//			@ApiResponse(responseCode = "403", description = "접근 권한 없음"),
			@ApiResponse(responseCode = "500", description = "계획 생성 실패"), })
	public ResponseEntity<?> insert() {
		try {
			int uid = getLoginUser().getUid();
			Plan plan = new Plan();
			plan.setUserUid(uid);
			PlanWithPaths pwp = pService.insert(plan);
			return handleSuccess(Map.of("result", pwp), HttpStatus.CREATED);
		} catch (Exception e) {
			return handleFail(e);
		}
	}

	@PatchMapping("/{planId}")
	@Operation(summary = "계획 수정", description = "계획을 수정한다.")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "계획 수정 성공"),
			@ApiResponse(responseCode = "403", description = "접근 권한 없음"),
			@ApiResponse(responseCode = "500", description = "계획 수정 실패"), })
	public ResponseEntity<?> update(@PathVariable int planId, @RequestBody PlanWithPaths pwp) {
		System.out.println("진입");
		System.out.println("🔍 isPlanDirty = " + pwp.getIsPlanDirty());
		System.out.println("🔍 isPathsDirty = " + pwp.getIsPathsDirty());
		try {
			int uid = getLoginUser().getUid();
			PlanWithPaths origin = pService.selectDetail(planId);
			if (uid != origin.getUserUid()) {
				return handleFail(new RuntimeException("접근 권한이 없습니다"), HttpStatus.FORBIDDEN);
			}
			pwp.setId(planId);
			pwp.setUserUid(uid);
			System.out.println(pwp);
			int result = pService.update(pwp);
			return handleSuccess(Map.of("result", result));	
		} catch (Exception e) {
			return handleFail(e);
		}
	}
	
	@DeleteMapping("/{planId}")
	@Operation(summary = "계획 삭제", description = "계획을 삭제한다.")
	@ApiResponses({ @ApiResponse(responseCode = "200", description = "계획 삭제 성공"),
			@ApiResponse(responseCode = "403", description = "접근 권한 없음"),
			@ApiResponse(responseCode = "500", description = "계획 삭제 실패"), })
	public ResponseEntity<?> delete(@PathVariable int planId) {
		try {
			int uid = getLoginUser().getUid();
			PlanWithPaths origin = pService.selectDetail(planId);
			if (uid != origin.getUserUid()) {
				return handleFail(new RuntimeException("접근 권한이 없습니다"), HttpStatus.FORBIDDEN);
			}
			int result = pService.delete(planId);
			return handleSuccess(Map.of("result", result));	
		} catch (Exception e) {
			return handleFail(e);
		}
	}
}
