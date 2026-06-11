package com.cibertec.authservice.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class AuthResponse {

	private String token;

	public String getToken() {
		return token;
	}

	public AuthResponse(String token) {
		super();
		this.token = token;
	}
	
	
}
