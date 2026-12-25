package praktikum.tests;

import org.junit.Test;
import praktikum.pages.MainPage;

public class ConstructorSectionTest extends BaseTest {
    @Test
    public void sectionsSwitch() {
        MainPage main = new MainPage(driver);
        // clickSection сам дожидается, что вкладка стала активной
        main.clickSection(main.getTabSauces());
        main.clickSection(main.getTabFillings());
        main.clickSection(main.getTabBuns());
    }
}