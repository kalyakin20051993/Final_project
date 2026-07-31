package utils;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.anyOf;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;

public class UserApiClient {

    private static final String BASE_URL = "https://qa-desk.education-services.ru/api";

    static {
        RestAssured.baseURI = BASE_URL;
    }

    public TestUser createUser() {
        String email = TestData.email();
        String password = TestData.password();

        Response response = given()
                .contentType("application/json")
                .body("{\"email\":\"" + email + "\",\"password\":\"" + password + "\",\"submitPassword\":\"" + password + "\"}")
                .when()
                .post("/signup")
                .then()
                .statusCode(201)
                .body("user.id", notNullValue())
                .body("access_token.access_token", notNullValue())
                .extract()
                .response();

        return new TestUser(
                response.path("user.id"),
                email,
                password,
                response.path("access_token.access_token")
        );
    }

    public void deleteAd(TestUser user, TestAd ad) {
        if (user == null || ad == null || ad.getId() <= 0) {
            return;
        }

        given()
                .header("Authorization", "Bearer " + user.getToken())
                .when()
                .delete("/listings/" + ad.getId())
                .then()
                .statusCode(anyOf(is(200), is(404)));
    }
}
