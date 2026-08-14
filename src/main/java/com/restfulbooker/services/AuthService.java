package com.restfulbooker.services;

import com.restfulbooker.base.BaseApiClient;
import com.restfulbooker.config.ConfigReader;
import com.restfulbooker.endpoints.ApiEndPoints;
import com.restfulbooker.pojo.AuthRequest;
import com.restfulbooker.pojo.AuthResponse;
import com.restfulbooker.utils.Log;

import io.restassured.response.Response;

public class AuthService extends BaseApiClient {

	public AuthResponse createToken(AuthRequest authRequest) {

		Log.logger.info("Sending AUTH Request");
		AuthResponse response = post(ApiEndPoints.AUTH, authRequest, AuthResponse.class);
		Log.logger.info("Token Generated Successfully");
		return response;
	}

	public Response createTokenResponse(AuthRequest authRequest) {
		Log.logger.info("Sending AUTH Request for Schema Validation");
		Response response =  postResponse(ApiEndPoints.AUTH, authRequest);
		Log.logger.info("AUTH Response Received");
		return response;
	}

	public String generateToken() {
		AuthRequest request = new AuthRequest();
		request.setUsername(ConfigReader.getProperty("username"));
		request.setPassword(ConfigReader.getProperty("password"));
		return createToken(request).getToken();
	}
}