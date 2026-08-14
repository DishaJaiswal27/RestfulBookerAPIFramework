package com.restfulbooker.utils;

import com.restfulbooker.services.AuthService;

public class TokenManager {
	private static String token;
	
	private TokenManager() {
		
	}
	
	public static synchronized String getToken(){
		if(token == null) {

			AuthService authService = new AuthService();
			token = authService.generateToken();
		}
		return token;
	}
}
