package com.restfulbooker.utils;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

import io.restassured.response.Response;

public final class SchemaValidator {

    private static final String SCHEMA_PATH = "schemas/";

    private SchemaValidator() {
    }

    public static void validate(Response response, String schemaFile) {

        response.then()
                .assertThat()
                .body(matchesJsonSchemaInClasspath(SCHEMA_PATH + schemaFile));

    }

}