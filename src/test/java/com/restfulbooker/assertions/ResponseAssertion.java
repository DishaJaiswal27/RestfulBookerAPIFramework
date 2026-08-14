package com.restfulbooker.assertions;

import org.testng.Assert;

import io.restassured.response.Response;

public class ResponseAssertion {

	private ResponseAssertion() {

	}

	public static void verifyStatusCode(Response response, int expectedStatusCode) {

		Assert.assertEquals(response.getStatusCode(), expectedStatusCode, "Status Code mismatch");

	}

	public static void verifyContentType(Response response, String expectedContentType) {

		Assert.assertTrue(response.getContentType().contains(expectedContentType), "Content Type mismatch");

	}

	public static void verifyResponseTime(Response response, long maxResponseTime) {

		Assert.assertTrue(response.time() < maxResponseTime, "Response time exceeded " + maxResponseTime + " ms");

	}

}