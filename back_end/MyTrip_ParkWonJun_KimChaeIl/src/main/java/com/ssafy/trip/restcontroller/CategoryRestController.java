package com.ssafy.trip.restcontroller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ssafy.trip.model.dto.Category;
import com.ssafy.trip.model.service.CategoryService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/v1/category")
@RequiredArgsConstructor
@Slf4j
@Tag(name="CategoryRestController", description = "카테고리 관련 기능 제공")
public class CategoryRestController implements RestControllerHelper {
	private final CategoryService cService;
	
	@PostMapping
	@Operation(summary = "카테고리 등록", description = "카테고리 등록을 처리한다.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "카테고리 등록 성공"),
            @ApiResponse(responseCode = "500", description = "카테고리 등록 실패"),
    })
	public ResponseEntity<?> insert(@RequestBody Category category){
		try {
			int result = cService.insert(category);
			return handleSuccess(Map.of("result",result),HttpStatus.CREATED);
		}catch(Exception e) {
			return handleFail(e);
		}
	}
	
	@PutMapping("/{id}")
	@Operation(summary = "카테고리 수정", description = "카테고리 수정을 처리한다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "카테고리 수정 성공"),
            @ApiResponse(responseCode = "500", description = "카테고리 수정 실패"),
    })
	public ResponseEntity<?> update(@PathVariable int id, @RequestBody Category category){
		try {
			category.setId(id);
			int result = cService.update(category);
			return handleSuccess(Map.of("result",result));
		}catch(Exception e) {
			return handleFail(e);
		}
	}
	
	@DeleteMapping("/{id}")
	@Operation(summary = "카테고리 삭제", description = "카테고리 삭제을 처리한다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "카테고리 삭제 성공"),
            @ApiResponse(responseCode = "500", description = "카테고리 삭제 실패"),
    })
	public ResponseEntity<?> delete(@PathVariable int id){
		try {
			int result = cService.delete(id);
			return handleSuccess(Map.of("result",result));
		}catch(Exception e) {
			return handleFail(e);
		}
	}
	
	@GetMapping
	@Operation(summary = "카테고리 목록 조회", description = "카테고리 목록 조회을 처리한다.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "카테고리 목록 조회 성공"),
			@ApiResponse(responseCode = "204", description = "조회는 성공했으나 카테고리가 없음"),
            @ApiResponse(responseCode = "500", description = "카테고리 목록 조회 실패"),
    })
	public ResponseEntity<?> select(){
		try {
			List<Category> result = cService.select();
			if(result==null || result.size()==0)
				return handleSuccess(Map.of("result",result),HttpStatus.NO_CONTENT);
			return handleSuccess(Map.of("result",result));
		}catch(Exception e) {
			return handleFail(e);
		}
	}
}
