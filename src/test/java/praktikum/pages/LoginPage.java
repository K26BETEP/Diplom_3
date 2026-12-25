package praktikum.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    private static final By EMAIL =
            By.xpath("//*[@id='root']/div/main/div/form/fieldset[1]/div/div/input");
    private static final By PASSWORD =
            By.xpath("//*[@id='root']/div/main/div/form/fieldset[2]/div/div/input");
    private static final By LOGIN_BUTTON =
            By.xpath("//*[@id='root']/div/main/div/form/button");
    private static final By REGISTER_LINK =
            By.xpath("//*[@id='root']/div/main/div/div/p[1]/a");
    private static final By FORGOT_PASSWORD_LINK =
            By.xpath("//*[@id='root']/div/main/div/div/p[2]/a");
    private static final By HEADER =
            By.xpath("//*[@id='root']/div/main/div/h2");

    public LoginPage(WebDriver driver) { super(driver); }

    public boolean isLoginFormVisible() { return isVisible(HEADER); }

    public void fillAndSubmit(String email, String password) {
        type(EMAIL, email);
        type(PASSWORD, password);
        click(LOGIN_BUTTON);
    }

    public void clickRegisterLink() { click(REGISTER_LINK); }
    public void clickForgotPassword() { click(FORGOT_PASSWORD_LINK); }
}