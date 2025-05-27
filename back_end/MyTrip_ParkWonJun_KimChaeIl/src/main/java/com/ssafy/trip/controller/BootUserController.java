package com.ssafy.trip.controller;

import java.util.Map;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.ssafy.trip.model.dto.User;
import com.ssafy.trip.model.service.UserService;

import lombok.RequiredArgsConstructor;

@Controller
@RequestMapping("/user")
@RequiredArgsConstructor
public class BootUserController {
	private final UserService uService;
	
	@GetMapping("/checkEmail")
    @ResponseBody
    private Map<String, ?> checkEmailDuplicate(@RequestParam String email) {
        try {
            User selected = uService.select(email);
            return Map.of("canUseEmail", selected == null);
        } catch (DataAccessException e) {
            e.printStackTrace();
            return Map.of("error", e.getMessage());
        }
    }
	
	@GetMapping("/checkNickName")
    @ResponseBody
    private Map<String, ?> checkNickNameDuplicate(@RequestParam String nickName) {
        try {
            User selected = uService.selectByNickName(nickName);
            return Map.of("canUseNickName", selected == null);
        } catch (DataAccessException e) {
            e.printStackTrace();
            return Map.of("error", e.getMessage());
        }
    }
}
