package org.example;

import org.testng.annotations.Test;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.testng.Assert.assertEquals;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import static io.restassured.RestAssured.*;

public class JsonShemaExample {
    @Test
    public void schemaExp(){
        baseURI = "https://dummyjson.com";
        given()
                .get("/users")
                .then()
                .assertThat().body(matchesJsonSchemaInClasspath("schema.json"));
    }
}
