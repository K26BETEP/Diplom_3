package praktikum.util;

import io.restassured.RestAssured;
import java.util.Map;
import java.util.UUID;

public class UserHelper {
    public static final String BASE_URL = "https://qa-stellarburgers.education-services.ru/";

    public final String email;
    public final String password;
    public final String name;

    public UserHelper() {
        this.email = "qa-test-" + UUID.randomUUID() + "@yandex.ru";
        this.password = "123456";
        this.name = "Тест";
    }

    public static void register(UserHelper user) {
        RestAssured.given().baseUri(BASE_URL).header("Content-Type", "application/json")
                .body(Map.of("email", user.email, "password", user.password, "name", user.name))
                .post("/api/auth/register").then().statusCode(200);
    }

    public static void delete(UserHelper user) {
        try {
            String token = RestAssured.given().baseUri(BASE_URL).header("Content-Type", "application/json")
                    .body(Map.of("email", user.email, "password", user.password))
                    .post("/api/auth/login").then().extract().path("accessToken");
            if (token == null) {
                return;
            }
            if (token.startsWith("Bearer ")) {
                token = token.substring(7);
            }
            RestAssured.given().baseUri(BASE_URL).header("Authorization", token)
                    .delete("/api/auth/user");
        } catch (Exception e) {
        }
    }

}
