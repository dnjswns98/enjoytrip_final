package com.ssafy.trip.config;

import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;

@Configuration
@OpenAPIDefinition(info = @Info(title = "SSAFY TRIP API 명세서", description = "API 명세서 테스트 입니다.", version = "v1"))
public class SwaggerConfig {
    
    @Bean
    OpenAPI openAPI() {
        SecurityScheme securityScheme = new SecurityScheme()
                .name("JWT")
                .type(SecurityScheme.Type.HTTP)
                .in(SecurityScheme.In.HEADER)
                .scheme("Bearer")
                .bearerFormat("JWT")
                .name("Authorization")
                // TODO 이메일에서 JWT 토큰으로 수정하기
                .description("인증 토큰을 입력해주세요 (Bearer 제외)");

        return new OpenAPI()
                .addSecurityItem(new SecurityRequirement().addList("JWT"))
                .components(new Components().addSecuritySchemes("JWT", securityScheme));
    }
    
    @Bean
    GroupedOpenApi memberOpenApi() {
        String[] paths = { "/api/v1/attractions/**" };
        return GroupedOpenApi.builder().group("Attractions 관련 API").pathsToMatch(paths).build();
    }

    @Bean
    GroupedOpenApi boardOpenApi() {
        String[] paths = { "/api/v1/boards/**" };
        return GroupedOpenApi.builder().group("Boards 관련 API").pathsToMatch(paths).build();
    }
    
    @Bean
    GroupedOpenApi sidoOpenApi() {
    	String[] paths = { "/api/v1/sidos/**" };
    	return GroupedOpenApi.builder().group("Sido 관련 API").pathsToMatch(paths).build();
    }
    
    @Bean
    GroupedOpenApi gugunOpenApi() {
    	String[] paths = { "/api/v1/guguns/**" };
    	return GroupedOpenApi.builder().group("Gugun 관련 API").pathsToMatch(paths).build();
    }
    
    @Bean
    GroupedOpenApi userOpenApi() {
    	String[] paths = { "/api/v1/users/**" };
    	return GroupedOpenApi.builder().group("User 관련 API").pathsToMatch(paths).build();
    }
    
    @Bean
    GroupedOpenApi planOpenApi() {
    	String[] paths = { "/api/v1/plans/me/**" };
    	return GroupedOpenApi.builder().group("Plan 관련 API").pathsToMatch(paths).build();
    }
    
    @Bean
    GroupedOpenApi noticeOpenApi() {
    	String[] paths = { "/api/v1/notices/**" };
    	return GroupedOpenApi.builder().group("Notice 관련 API").pathsToMatch(paths).build();
    }
    
    @Bean
    GroupedOpenApi categoryOpenApi() {
    	String[] paths = { "/api/v1/category/**" };
    	return GroupedOpenApi.builder().group("Category 관련 API").pathsToMatch(paths).build();
    }
    @Bean
    GroupedOpenApi contentTypeOpenApi() {
    	String[] paths = { "/api/v1/contenttypes/**" };
    	return GroupedOpenApi.builder().group("ContentType 관련 API").pathsToMatch(paths).build();
    }
    @Bean
    GroupedOpenApi aiOpenApi() {
    	String[] paths = { "/api/ai/**" };
    	return GroupedOpenApi.builder().group("AI 관련 API").pathsToMatch(paths).build();
    }
    @Bean
    GroupedOpenApi reviewOpenApi() {
    	String[] paths = { "/api/v1/reviews/**" };
    	return GroupedOpenApi.builder().group("Review 관련 API").pathsToMatch(paths).build();
    }
}
