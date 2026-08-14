package com.restfulbooker.base;

import static io.restassured.RestAssured.given;

import com.restfulbooker.exceptions.ApiException;
import com.restfulbooker.specifications.RequestSpecificationManager;

import io.restassured.response.Response;

public abstract class BaseApiClient {

	protected <T> T post(String endpoint, Object body, Class<T> responseClass) {

		try {
			return given().spec(RequestSpecificationManager.getRequestSpecification()).body(body).when().post(endpoint)
					.then().extract().as(responseClass);
		} catch (Exception e) {

			throw new ApiException("POST request failed : " + endpoint, e);
		}
	}

	protected Response postResponse(String endpoint, Object body) {

		return given().spec(RequestSpecificationManager.getRequestSpecification()).body(body).when().post(endpoint)
				.then().extract().response();
	}

	protected <T> T get(String endpoint, int id, Class<T> responseClass) {

		return given().spec(RequestSpecificationManager.getRequestSpecification()).pathParam("id", id).when()
				.get(endpoint).then().extract().as(responseClass);
	}

	protected Response getResponse(String endpoint, int id) {

		return given().spec(RequestSpecificationManager.getRequestSpecification()).pathParam("id", id).when()
				.get(endpoint).then().extract().response();
	}

	protected <T> T put(String endpoint, int id, Object body, String token, Class<T> responseClass) {

		return given().spec(RequestSpecificationManager.getRequestSpecification()).cookie("token", token)
				.pathParam("id", id).body(body).when().put(endpoint).then().extract().as(responseClass);
	}

	protected Response putResponse(String endpoint, int id, Object body, String token) {

		return given().spec(RequestSpecificationManager.getRequestSpecification()).cookie("token", token)
				.pathParam("id", id).body(body).when().put(endpoint).then().extract().response();
	}

	protected <T> T patch(String endpoint, int id, Object body, String token, Class<T> responseClass) {

		return given().spec(RequestSpecificationManager.getRequestSpecification()).cookie("token", token)
				.pathParam("id", id).body(body).when().patch(endpoint).then().extract().as(responseClass);
	}

	protected Response patchResponse(String endpoint, int id, Object body, String token) {

		return given().spec(RequestSpecificationManager.getRequestSpecification()).cookie("token", token)
				.pathParam("id", id).body(body).when().patch(endpoint).then().extract().response();
	}

	protected Response delete(String endpoint, int id, String token) {

		return given().spec(RequestSpecificationManager.getRequestSpecification()).cookie("token", token)
				.pathParam("id", id).when().delete(endpoint).then().extract().response();

	}

}