package utils;

import io.restassured.RestAssured;

import static io.restassured.RestAssured.given;

public class UserApiClient {

    public static String createUser() {

        String email = "user" + System.currentTimeMillis() + "@test.com";

        given()
                .contentType("application/json")
                .body("{\"email\":\"" + email + "\",\"password\":\"123456\"}")
                .post("https://qa-desk.education-services.ru/api/register");

        return email;
    }

    public static String loginAndGetToken() {

        return given()
                .contentType("application/json")
                .body("{\"email\":\"test@test.com\",\"password\":\"123456\"}")
                .post("https://qa-desk.education-services.ru/api/login")
                .then()
                .extract()
                .path("token");
    }

    public static void createAd(String token, String title, String desc) {

        given()
                .contentType("application/json")
                .header("Authorization", "Bearer " + token)
                .body("{\"title\":\"" + title + "\", \"description\":\"" + desc + "\"}")
                .post("https://qa-desk.education-services.ru/api/ads")
                .then()
                .statusCode(201);
    }
}