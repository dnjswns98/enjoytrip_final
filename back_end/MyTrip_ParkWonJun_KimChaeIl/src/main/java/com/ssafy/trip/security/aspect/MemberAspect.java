package com.ssafy.trip.security.aspect;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import com.ssafy.trip.model.dto.User;

import lombok.extern.slf4j.Slf4j;

@Aspect
@Component
@Slf4j
public class MemberAspect {
    @Autowired
    PasswordEncoder encoder;

//    @Before("execution( * com.ssafy..dao.*.insert(com.ssafy.trip.model.dto.User)) && args(member)")
    @Before("execution(* com.ssafy.trip.model.service.UserService.*(..)) && args(user)")
    public void encodeMemberPassword(User user) {
        String rawPw = user.getPassword();
        // 이미 암호화된 형태인지 체크 (BCrypt는 $2a$로 시작)
        if (rawPw != null && !rawPw.startsWith("{bcrypt}") && !rawPw.startsWith("$2a$")) {
            log.debug("비밀번호 암호화 적용");
            user.setPassword(encoder.encode(rawPw));
        } else {
            log.debug("비밀번호는 이미 암호화된 상태");
        }
    }

}
