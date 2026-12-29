package praktikum.tests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import praktikum.pages.MainPage;

import static org.junit.Assert.assertTrue;

public class ConstructorSectionTest extends BaseTest {

    @Test
    @DisplayName("Переход к разделу «Булки»")
    @Description("Проверка, что клик по вкладке «Булки» делает её активной: "
            + "в атрибуте class появляется tab_tab_type_current")
    public void switchToBunsTab() {
        MainPage main = new MainPage(driver);
        main.clickBunsTab();
        assertTrue("Вкладка «Булки» должна стать активной", main.isBunsTabActive());
    }

    @Test
    @DisplayName("Переход к разделу «Соусы»")
    @Description("Проверка, что клик по вкладке «Соусы» делает её активной: "
            + "в атрибуте class появляется tab_tab_type_current")
    public void switchToSaucesTab() {
        MainPage main = new MainPage(driver);
        main.clickSaucesTab();
        assertTrue("Вкладка «Соусы» должна стать активной", main.isSaucesTabActive());
    }

    @Test
    @DisplayName("Переход к разделу «Начинки»")
    @Description("Проверка, что клик по вкладке «Начинки» делает её активной: "
            + "в атрибуте class появляется tab_tab_type_current")
    public void switchToFillingsTab() {
        MainPage main = new MainPage(driver);
        main.clickFillingsTab();
        assertTrue("Вкладка «Начинки» должна стать активной", main.isFillingsTabActive());
    }
}