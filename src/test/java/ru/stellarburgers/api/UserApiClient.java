package ru.stellarburgers.api;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import ru.stellarburgers.api.models.User;

import static io.restassured.RestAssured.given;

public class UserApiClient {
    private static final String BASE_URL = "https://stellarburgers.education-services.ru";
    private final RequestSpecification baseRequestSpec;

    public UserApiClient() {
        baseRequestSpec = new RequestSpecBuilder()
                .setBaseUri(BASE_URL)
                .setContentType(ContentType.JSON)
                .log(LogDetail.ALL)
                .build();
    }

    public Response createUser(User user) {
        return given()
                .spec(baseRequestSpec)
                .body(user)
                .when()
                .post("/api/auth/register")
                .then()
                .extract().response();
    }

    public Response loginUser(User user) {
        return given()
                .spec(baseRequestSpec)
                .body(user)
                .when()
                .post("/api/auth/login")
                .then()
                .extract().response();
    }

    public Response deleteUser(String accessToken) {
        return given()
                .spec(baseRequestSpec)
                .header("Authorization", accessToken)
                .when()
                .delete("/api/auth/user")
                .then()
                .extract().response();
    }

    public String getAccessTokenFromResponse(Response response) {
        return response.jsonPath().getString("accessToken");
    }
}