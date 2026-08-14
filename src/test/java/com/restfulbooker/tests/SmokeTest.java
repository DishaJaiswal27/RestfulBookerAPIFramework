package com.restfulbooker.tests;

import org.testng.annotations.Test;

import com.restfulbooker.endpoints.ApiEndPoints;
import com.restfulbooker.specifications.RequestSpecificationManager;

import static io.restassured.RestAssured.*;

public class SmokeTest {
	
	@Test
	public void verifyBookingAPIIsUp() {
		given().spec(RequestSpecificationManager.getRequestSpecification())
		.when().get(ApiEndPoints.BOOKING)
		.then().log().all().statusCode(200);
	}

}
