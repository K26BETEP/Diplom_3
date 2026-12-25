package praktikum.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Step;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Test;
import praktikum.pages.LoginPage;
import praktikum.pages.MainPage;
import praktikum.pages.RegisterPage;
import praktikum.util.UserHelper;

import static org.junit.Assert.assertTrue;

public class RegisterTest extends BaseTest {
    private final UserHelper user = new UserHelper();

    @After
    public void cleanup() {
        UserHelper.delete(user);
    }

    @Step("Открытие страницы регистрации через кнопку «Войти в аккаунт» и ссылку «Зарегистрироваться»")
    private RegisterPage openRegisterPage() {
        MainPage main = new MainPage(driver);
        main.clickLoginButton();
        LoginPage login = new LoginPage(driver);
        login.clickRegisterLink();
        return new RegisterPage(driver);
    }

    @Test
    @DisplayName("Успешная регистрация нового пользователя")
    @Description("Проверка: пользователь с корректными данными регистрируется, "
            + "после чего происходит переход на страницу входа")
    public void successfulRegistration() {
        RegisterPage register = openRegisterPage();
        register.fillAndSubmit(user.name, user.email, user.password);
        assertTrue("После регистрации должна открыться форма входа",
                new LoginPage(driver).isLoginFormVisible());
    }

    @Test
    @DisplayName("Регистрация с паролем короче 6 символов показывает ошибку")
    @Description("Проверка: при попытке регистрации с паролем «12345» под полем пароля "
            + "появляется сообщение «Некорректный пароль», регистрация не выполняется")
    public void tooShortPasswordShowsError() {
        RegisterPage register = openRegisterPage();
        register.fillAndSubmit(user.name, user.email, "12345");
        assertTrue("Должно отображаться сообщение «Некорректный пароль»",
                register.isPasswordErrorVisible());
    }
}