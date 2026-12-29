package praktikum.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends BasePage {

    private static final By NAME = By.xpath(".//form//fieldset[1]//input");
    private static final By EMAIL = By.xpath(".//form//fieldset[2]//input");
    private static final By PASSWORD = By.xpath(".//form//fieldset[3]//input");
    private static final By REGISTER_BUTTON =
            By.xpath(".//button[text()='Зарегистрироваться']");
    private static final By LOGIN_LINK =
            By.xpath(".//a[text()='Войти']");
    private static final By PASSWORD_ERROR =
            By.xpath(".//p[contains(@class,'input__error')][contains(text(),'Некорректный пароль')]");

    public RegisterPage(WebDriver driver) { super(driver); }

    @Step("Заполнение формы регистрации и нажатие кнопки «Зарегистрироваться»")
    public void fillAndSubmit(String name, String email, String password) {
        type(NAME, name);
        type(EMAIL, email);
        type(PASSWORD, password);
        click(REGISTER_BUTTON);
    }

    @Step("Проверка, что отображается ошибка «Некорректный пароль»")
    public boolean isPasswordErrorVisible() { return isVisible(PASSWORD_ERROR); }

    @Step("Клик по ссылке «Войти»")
    public void clickLoginLink() { click(LOGIN_LINK); }
}