package praktikum.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage extends BasePage {
    private static final By LOGIN_BUTTON =
            By.xpath("//*[@id='root']/div/main/section[2]/div/button");
    private static final By PERSONAL_CABINET =
            By.xpath("//*[@id='root']/div/header/nav/a");
    private static final By MAKE_ORDER_BUTTON =
            By.xpath("//button[contains(text(),'Оформить заказ')]");

    private static final String TABS_BLOCK =
            "//*[@id='root']/div/main/section[1]/div[1]";
    private static final By TAB_BUNS = By.xpath(TABS_BLOCK + "/div[1]");
    private static final By TAB_SAUCES = By.xpath(TABS_BLOCK + "/div[2]");
    private static final By TAB_FILLINGS = By.xpath(TABS_BLOCK + "/div[3]");
    private static final By ACTIVE_TAB =
            By.xpath("//div[contains(@class,'tab_type_current')]");

    public MainPage(WebDriver driver) { super(driver); }

    public void clickLoginButton() { click(LOGIN_BUTTON); }
    public void clickPersonalCabinet() { click(PERSONAL_CABINET); }
    public boolean isLoggedIn() { return isVisible(MAKE_ORDER_BUTTON); }

    public void clickSection(By tab) {
        click(tab);
        // клик может «не зачесться», пока React перерисовывает вкладку —
        // ждём активную вкладку, при необходимости кликаем ещё раз
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(ACTIVE_TAB));
        } catch (org.openqa.selenium.TimeoutException e) {
            click(tab);
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(ACTIVE_TAB));
        }
    }

    public By getTabBuns() { return TAB_BUNS; }
    public By getTabSauces() { return TAB_SAUCES; }
    public By getTabFillings() { return TAB_FILLINGS; }
}