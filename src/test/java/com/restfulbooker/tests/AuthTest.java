package com.restfulbooker.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.restfulbooker.services.AuthService;

public class AuthTest {
	
	@Test
	public void verifyTokenGeneration() {
		
		AuthService authService = new AuthService();
		String token = authService.generateToken();
		System.out.println(token);
		Assert.assertNotNull(token);
	}

}
