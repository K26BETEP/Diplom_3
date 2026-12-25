package praktikum.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ForgotPasswordPage extends BasePage {
    private static final By LOGIN_LINK =
            By.xpath("//*[@id='root']/div/main/div/div/p/a");

    public ForgotPasswordPage(WebDriver driver) { super(driver); }

    public void clickLoginLink() { click(LOGIN_LINK); }
}