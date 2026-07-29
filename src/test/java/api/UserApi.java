package api;

import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserApi {

    public static String registerUser(String email, String password) {

        Response response =
                given()
                        .contentType("application/json")
                        .body("{\"email\":\"" + email + "\", \"password\":\"" + password + "\"}")
                        .post("https://qa-desk.education-services.ru/api/register");

        return response.path("token");
    }
}