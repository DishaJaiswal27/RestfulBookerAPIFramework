package com.restfulbooker.specifications;

import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.ResponseSpecification;

public class ResponseSpecificationManager {
	
	private ResponseSpecificationManager() {
		
	}
	
	public static ResponseSpecification getResponseSpecfication() {
		return new ResponseSpecBuilder().expectContentType("application/json").build();
	}

}
