package com.restfulbooker.specifications;

import com.restfulbooker.config.ConfigReader;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

public class RequestSpecificationManager {

	private RequestSpecificationManager() {

	}

	public static RequestSpecification getRequestSpecification() {
		return new RequestSpecBuilder().setBaseUri(ConfigReader.getProperty("base.url"))
				.setContentType("application/json").setAccept("application/json").build();
	}
}
