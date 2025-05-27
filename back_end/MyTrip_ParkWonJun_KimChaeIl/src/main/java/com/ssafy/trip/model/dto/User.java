package com.ssafy.trip.model.dto;

import java.util.ArrayList;
import java.util.Base64;
import java.util.Date;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class User {
	private int uid;
	private String email;
	private String password;
	private String name;
	private int gender;
	private Date birthDate;
	private String phone;
	private String nickName;
	private String registDateTime;
	private String role;
	private byte[] profile;
	private String refresh;
	
	public String getProfileImg() {
        if (profile != null) {
            return "data:image/jpeg;base64," + Base64.getEncoder().encodeToString(profile);
        } else {
            return "/img/profile.png";
        }
    }
}
