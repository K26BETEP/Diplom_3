package praktikum.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage extends BasePage {
    private static final By LOGIN_BUTTON =
            By.xpath(".//button[text()='Войти в аккаунт']");
    private static final By PERSONAL_CABINET =
            By.xpath(".//header//a[@href='/account']");
    private static final By MAKE_ORDER_BUTTON =
            By.xpath(".//button[contains(text(),'Оформить заказ')]");

    private static final By TAB_BUNS =
            By.xpath(".//span[text()='Булки']/..");
    private static final By TAB_SAUCES =
            By.xpath(".//span[text()='Соусы']/..");
    private static final By TAB_FILLINGS =
            By.xpath(".//span[text()='Начинки']/..");

    private static final By ACTIVE_TAB =
            By.xpath(".//div[contains(@class,'tab_tab_type_current')]");

    public MainPage(WebDriver driver) { super(driver); }

    @Step("Клик по кнопке «Войти в аккаунт»")
    public void clickLoginButton() { click(LOGIN_BUTTON); }

    @Step("Переход в личный кабинет")
    public void clickPersonalCabinet() { click(PERSONAL_CABINET); }

    @Step("Проверка, что пользователь авторизован (видна кнопка «Оформить заказ»)")
    public boolean isLoggedIn() { return isVisible(MAKE_ORDER_BUTTON); }

    @Step("Клик по вкладке «Булки»")
    public void clickBunsTab() { activateTab(TAB_BUNS); }

    @Step("Клик по вкладке «Соусы»")
    public void clickSaucesTab() { activateTab(TAB_SAUCES); }

    @Step("Клик по вкладке «Начинки»")
    public void clickFillingsTab() { activateTab(TAB_FILLINGS); }

    @Step("Проверка, что активна вкладка «Булки»")
    public boolean isBunsTabActive() { return isTabActive(TAB_BUNS); }

    @Step("Проверка, что активна вкладка «Соусы»")
    public boolean isSaucesTabActive() { return isTabActive(TAB_SAUCES); }

    @Step("Проверка, что активна вкладка «Начинки»")
    public boolean isFillingsTabActive() { return isTabActive(TAB_FILLINGS); }

    private void activateTab(By tab) {
        try {
            click(tab);
            waitTabActive(tab);
        } catch (org.openqa.selenium.TimeoutException e) {
            click(tab);
            waitTabActive(tab);
        }
    }

    private void waitTabActive(By tab) {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.attributeContains(tab, "class", "tab_tab_type_current"));
    }

    private boolean isTabActive(By tab) {
        try {
            WebElement element = new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(tab));
            return element.getAttribute("class").contains("tab_tab_type_current");
        } catch (org.openqa.selenium.TimeoutException e) {
            return false;
        }
    }
}