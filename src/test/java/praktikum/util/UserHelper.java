package praktikum.util;

import io.qameta.allure.Step;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import praktikum.model.LoginRequest;
import praktikum.model.User;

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

    @Step("Регистрация нового пользователя")
    public static void register(UserHelper user) {
        RestAssured.given()
                .baseUri(BASE_URL)
                .contentType(ContentType.JSON)
                .body(new User(user.email, user.password, user.name))
                .post("/api/auth/register")
                .then()
                .statusCode(200);
    }

    @Step("Авторизация пользователя и получение токена")
    public static String loginAndGetToken(UserHelper user) {
        String token = RestAssured.given()
                .baseUri(BASE_URL)
                .contentType(ContentType.JSON)
                .body(new LoginRequest(user.email, user.password))
                .post("/api/auth/login")
                .then()
                .statusCode(200)
                .extract()
                .path("accessToken");
        if (token != null && token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        return token;
    }

    @Step("Удаление тестового пользователя")
    public static void delete(UserHelper user) {
        try {
            String token = RestAssured.given()
                    .baseUri(BASE_URL)
                    .contentType(ContentType.JSON)
                    .body(new LoginRequest(user.email, user.password))
                    .post("/api/auth/login")
                    .then()
                    .extract()
                    .path("accessToken");
            if (token == null) {
                return;
            }
            if (token.startsWith("Bearer ")) {
                token = token.substring(7);
            }
            RestAssured.given()
                    .baseUri(BASE_URL)
                    .header("Authorization", token)
                    .delete("/api/auth/user");
        } catch (Exception e) {
        }
    }
}