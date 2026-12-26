package praktikum.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import praktikum.pages.*;
import praktikum.util.UserHelper;

import static org.junit.Assert.assertTrue;

public class LoginTest extends BaseTest {
    private UserHelper user;

    @Before
    public void createUser() {
        user = new UserHelper();
        UserHelper.register(user);
    }

    @After
    public void cleanup() {
        UserHelper.delete(user);
    }

    @Step("Вход на форме логина: email = {email}")
    private void loginOnForm(String email) {
        new LoginPage(driver).fillAndSubmit(email, user.password);
    }

    @Test
    @DisplayName("Вход по кнопке «Войти в аккаунт» на главной")
    @Description("Проверка: клик по кнопке «Войти в аккаунт» открывает форму входа, "
            + "после авторизации становится доступна кнопка «Оформить заказ»")
    public void loginViaMainButton() {
        MainPage main = new MainPage(driver);
        main.clickLoginButton();
        loginOnForm(user.email);
        assertTrue("После входа должна быть видна кнопка «Оформить заказ»", main.isLoggedIn());
    }

    @Test
    @DisplayName("Вход через личный кабинет")
    @Description("Проверка: переход в личный кабинет с главной страницы ведёт на форму входа, "
            + "после авторизации становится доступна кнопка «Оформить заказ»")
    public void loginViaPersonalCabinet() {
        MainPage main = new MainPage(driver);
        main.clickPersonalCabinet();
        loginOnForm(user.email);
        assertTrue("После входа должна быть видна кнопка «Оформить заказ»", main.isLoggedIn());
    }

    @Test
    @DisplayName("Вход через ссылку «Зарегистрироваться» из формы входа")
    @Description("Проверка: со страницы регистрации по ссылке «Войти» пользователь возвращается "
            + "на форму входа и успешно авторизуется")
    public void loginViaRegisterFormLink() {
        MainPage main = new MainPage(driver);
        main.clickLoginButton();
        LoginPage login = new LoginPage(driver);
        login.clickRegisterLink();
        new RegisterPage(driver).clickLoginLink();
        loginOnForm(user.email);
        assertTrue("После входа должна быть видна кнопка «Оформить заказ»", main.isLoggedIn());
    }

    @Test
    @DisplayName("Вход через ссылку «Восстановить пароль» из формы входа")
    @Description("Проверка: со страницы восстановления пароля по ссылке «Войти» пользователь "
            + "возвращается на форму входа и успешно авторизуется")
    public void loginViaForgotPasswordFormLink() {
        MainPage main = new MainPage(driver);
        main.clickLoginButton();
        LoginPage login = new LoginPage(driver);
        login.clickForgotPassword();
        new ForgotPasswordPage(driver).clickLoginLink();
        loginOnForm(user.email);
        assertTrue("После входа должна быть видна кнопка «Оформить заказ»", main.isLoggedIn());
    }
}