package com.i2i.automation.api;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class ApiTest {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }

    @Test
    public void testGetPostsList() {
        Response response = given()
            .when()
                .get("/posts/1")
            .then()
                .extract().response();

        Assert.assertEquals(response.statusCode(), 200, "Status code is not 200 OK");
        Assert.assertTrue(response.time() < 5000, "Response took too long");
        int userId = response.jsonPath().getInt("userId");
        Assert.assertEquals(userId, 1, "userId value is incorrect");
    }

    @Test
    public void testCreateNewPost() {
        String requestBody = "{\n" +
                "  \"title\": \"foo\",\n" +
                "  \"body\": \"bar\",\n" +
                "  \"userId\": 1\n" +
                "}";

        given()
            .contentType(ContentType.JSON)
            .body(requestBody)
        .when()
            .post("/posts")
        .then()
            .statusCode(201)
            .body("title", equalTo("foo"))
            .body("body", equalTo("bar"))
            .body("userId", equalTo(1))
            .body("id", notNullValue());
    }
}
