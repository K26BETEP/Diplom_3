package praktikum.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends BasePage {
    private static final By NAME =
            By.xpath("//*[@id='root']/div/main/div/form/fieldset[1]/div/div/input");
    private static final By EMAIL =
            By.xpath("//*[@id='root']/div/main/div/form/fieldset[2]/div/div/input");
    private static final By PASSWORD =
            By.xpath("//*[@id='root']/div/main/div/form/fieldset[3]/div/div/input");
    private static final By REGISTER_BUTTON =
            By.xpath("//*[@id='root']/div/main/div/form/button");
    private static final By LOGIN_LINK =
            By.xpath("//*[@id='root']/div/main/div/div/p/a");
    private static final By PASSWORD_ERROR =
            By.xpath("//p[contains(@class,'input__error')][contains(text(),'Некорректный пароль')]");

    public RegisterPage(WebDriver driver) { super(driver); }

    public void fillAndSubmit(String name, String email, String password) {
        type(NAME, name);
        type(EMAIL, email);
        type(PASSWORD, password);
        click(REGISTER_BUTTON);
    }

    public boolean isPasswordErrorVisible() { return isVisible(PASSWORD_ERROR); }
    public void clickLoginLink() { click(LOGIN_LINK); }
}