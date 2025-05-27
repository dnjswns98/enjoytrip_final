package com.ssafy.trip.security.config;

import java.util.Arrays;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.ssafy.trip.security.filter.JWTAuthenticationFilter;
import com.ssafy.trip.security.filter.JWTVerificationFilter;
import com.ssafy.trip.security.service.CustomUserDetailService;

@Configuration
public class APISecurityConfig {

    @Bean
    // Spring Security 5.4 이상에서 AuthenticationManager를 Bean으로 사용하려면 명시적 등록 필요
    AuthenticationManager authenticationManager(AuthenticationConfiguration authConfig) throws Exception {

        return authConfig.getAuthenticationManager();
    }

    // TODO: 06-1. SecurityFilterChain을 생성한다.
    @Bean
    @Order(1) // 낮을 수록 우선순위가 높음. 생략 시 가장 낮음
    public SecurityFilterChain apiSecurityFilterChain(
            HttpSecurity http,
            CustomUserDetailService userDetailsService,
            JWTAuthenticationFilter authFilter,
            JWTVerificationFilter jwtVerifyFilter,
            @Qualifier("corsConfigurationSource") CorsConfigurationSource corsConfig)
            throws Exception {

        http.securityMatcher("/api/**") // SecurityFilterChain의 동작 범위 설정
                .cors(cors -> cors.configurationSource(corsConfig))  // 명시적 CORS 설정 사용
                .userDetailsService(userDetailsService)
                .csrf(csrf -> csrf.disable())// Csrf 설정 무력화
                .sessionManagement(// 세션 설정 - 세션 사용하지 않음
                        session -> session
                                .sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests( // 인가 정보 확인이 필요한 경로 설정
                        authorize -> authorize
                        		.requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                        		.requestMatchers(HttpMethod.PATCH,"/api/v1/users/grant/**","/api/v1/users/revoke/**").hasRole("ADMIN")
                        		.requestMatchers(HttpMethod.GET,"/api/v1/users/search/**").hasRole("ADMIN")                                
                        		.requestMatchers("/api/v1/etc/**", "/api/auth/**","/api/v1/users").permitAll()   // 기타 경로와 인증 처리 경로는 허용
                                .requestMatchers(HttpMethod.GET, "/api/v1/boards/**", "/api/v1/attractions/**","/api/v1/guguns/**","/api/v1/sidos/**").permitAll() // /api/v1/boards/** get 요청 허용
                                .requestMatchers(HttpMethod.GET, "/user/checkEmail").permitAll()
                                .requestMatchers(HttpMethod.POST, "/api/v1/users").permitAll() // /api/v1/users 자체는 허용
                                .requestMatchers(HttpMethod.GET, "/api/v1/notices/**").permitAll()
                                .requestMatchers("/api/v1/notices/**").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.GET, "/api/v1/category/**").permitAll()
                                .requestMatchers("/api/v1/category/**").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.GET, "/api/v1/contenttypes/**").permitAll()
                                .requestMatchers("/api/v1/plans/me/**").hasRole("GENERAL")
                                .requestMatchers("/api/ai/**").permitAll()
                                .requestMatchers(HttpMethod.GET, "/api/v1/reviews/**").permitAll()
                                .anyRequest().authenticated())
                // Filter의 위치 지정
                .addFilterBefore(jwtVerifyFilter, UsernamePasswordAuthenticationFilter.class)
                .addFilterAt(authFilter, UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }

    // TODO: 06-2. Filter 수준에서 동작하기 위한 CorsConfigurationSource를 구성하고 적용하자.
    //  WebMvcConfigurer는 cors 설정은 무의미
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(Arrays.asList("*"));
        configuration.setAllowedMethods(Arrays.asList("GET", "POST", "PUT", "DELETE", "OPTIONS", "PATCH"));
        configuration.setAllowedHeaders(Arrays.asList("*"));

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/api/**", configuration);
        source.registerCorsConfiguration("/member/checkEmail", configuration);

        return source;
    }
}
