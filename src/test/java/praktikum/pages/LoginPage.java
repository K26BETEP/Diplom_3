package praktikum.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    private static final By EMAIL =
            By.xpath(".//input[@type='text' and @name='name']");
    private static final By PASSWORD =
            By.xpath(".//input[@type='password' and @name='Пароль']");
    private static final By LOGIN_BUTTON =
            By.xpath(".//button[text()='Войти']");
    private static final By REGISTER_LINK =
            By.xpath(".//a[text()='Зарегистрироваться']");
    private static final By FORGOT_PASSWORD_LINK =
            By.xpath(".//a[text()='Восстановить пароль']");
    private static final By HEADER =
            By.xpath(".//h2[text()='Вход']");

    public LoginPage(WebDriver driver) { super(driver); }

    @Step("Проверка, что форма входа отображается")
    public boolean isLoginFormVisible() { return isVisible(HEADER); }

    @Step("Заполнение формы входа и нажатие кнопки «Войти»")
    public void fillAndSubmit(String email, String password) {
        type(EMAIL, email);
        type(PASSWORD, password);
        click(LOGIN_BUTTON);
    }

    @Step("Клик по ссылке «Зарегистрироваться»")
    public void clickRegisterLink() { click(REGISTER_LINK); }

    @Step("Клик по ссылке «Восстановить пароль»")
    public void clickForgotPassword() { click(FORGOT_PASSWORD_LINK); }
}