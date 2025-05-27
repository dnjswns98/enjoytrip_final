package com.ssafy.trip.security.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ssafy.trip.model.dto.User;
import com.ssafy.trip.model.service.UserService;
import com.ssafy.trip.restcontroller.RestControllerHelper;
import com.ssafy.trip.security.util.JWTUtil;

import io.jsonwebtoken.JwtException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Slf4j
public class JwtController implements RestControllerHelper {

    private final JWTUtil jwtUtil;
    private final UserService userService;

    private record RefreshRequestDto(String refreshToken) {}

    // TODO: 09-1. /api/auth/refresh요청 처리를 위한 handler 메서드를 살펴보자.
    @PostMapping("/refresh")
    public ResponseEntity<?> refreshAccessToken(@RequestBody RefreshRequestDto requestDto) {
        String refreshToken = requestDto.refreshToken();
        if (refreshToken == null || refreshToken.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", "Refresh token is required"));
        }
        try {
            // 1. Refresh Token 유효성 검증 (JWT 자체) 및 이메일 추출
            Map<String, Object> claims = jwtUtil.getClaims(refreshToken);
            String email = (String) claims.get("email"); // Refresh Token 생성 시 넣었던 클레임 키

            if (email == null) {
                throw new JwtException("Invalid refresh token: email claim missing");
            }

            // 2. DB에서 사용자 조회 및 Refresh Token 일치 여부 확인
            User user = userService.select(email);

            if (user == null || user.getRefresh() == null || !user.getRefresh().equals(refreshToken)) {
                log.warn("Invalid or mismatched refresh token for user: {}", email);
                // 보안: DB의 토큰과 불일치 시, 해당 사용자의 DB 토큰을 무효화(null 처리)하는 것도 고려
                // userService.invalidateRefreshToken(email);
                return handleFail(new JwtException("Invalid refresh token"), HttpStatus.UNAUTHORIZED);
            }

            // 3. 새 Access Token 생성
            String newAccessToken = jwtUtil.createAccessToken(user);

            // 4. Refresh Token Rotation: 새 Refresh Token 생성 및 DB 업데이트 - 보안 상 권장
            String newRefreshToken = jwtUtil.createRefreshToken(user);
            user.setRefresh(newRefreshToken); // User 객체에 새 Refresh Token 설정
            userService.update(user); // DB에 새 Refresh Token 저장

            // 5. 새 토큰들을 응답으로 반환
            return handleSuccess(Map.of("accessToken", newAccessToken, "refreshToken", newRefreshToken));

        } catch (Exception e) {
            log.error("Error during token refresh", e);
            return handleFail(e);
        } finally {
        }
    }

    // TODO: 11-1. /api/auth/logout 요청 처리를 위한 handler 메서드를 살펴보자.
    @PostMapping("/logout")
    public ResponseEntity<?> logout(@RequestBody RefreshRequestDto requestDto) {
        String refreshToken = requestDto.refreshToken();

        if (refreshToken == null || refreshToken.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of("error", "Refresh token is required"));
        }

        try {
            // 1. Refresh Token 유효성 검증 (JWT 자체) 및 이메일 추출
            Map<String, Object> claims = jwtUtil.getClaims(refreshToken);
            String email = (String) claims.get("email"); // Refresh Token 생성 시 넣었던 클레임 키

            if (email == null) {
                throw new JwtException("Invalid refresh token: email claim missing");
            }

            // 2. DB에서 사용자 조회 및 Refresh Token 일치 여부 확인
            User user = userService.select(email);
            if (user != null) {
                user.setRefresh(null); // User 객체에 새 Refresh Token 설정
                userService.update(user); // DB에 새 Refresh Token 저장
            }
            // 5. 새 토큰들을 응답으로 반환
            return handleSuccess(Map.of("accessToken", "", "refreshToken", ""), HttpStatus.OK);

        } catch (Exception e) {
            log.error("Error during token refresh", e);
            return handleFail(e);
        }
    }
}
