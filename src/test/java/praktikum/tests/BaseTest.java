package praktikum.tests;

import io.qameta.allure.Allure;
import org.junit.Before;
import org.junit.Rule;
import org.junit.rules.TestWatcher;
import org.junit.runner.Description;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.ByteArrayInputStream;
import java.io.File;

public class BaseTest {
    protected static final String BASE_URL = "https://qa-stellarburgers.education-services.ru/";
    protected WebDriver driver;

    @Rule
    public TestWatcher screenshotRule = new TestWatcher() {
        @Override
        protected void failed(Throwable e, Description description) {
            if (driver != null) {
                Allure.addAttachment("Скриншот при падении",
                        new ByteArrayInputStream(((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES)));
            }
        }

        @Override
        protected void finished(Description description) {
            if (driver != null) {
                driver.quit();
                driver = null;
            }
        }
    };

    @Before
    public void setUp() {
        String browser = System.getProperty("browser", "chrome");
        ChromeOptions options = new ChromeOptions();
        if ("yandex".equalsIgnoreCase(browser)) {
            String binary = findYandexBinary();
            if (binary == null) {
                throw new IllegalStateException(
                        "Яндекс Браузер не найден. Укажите путь через -DyandexBinary=\"C:\\...\\browser.exe\"");
            }
            options.setBinary(binary);
            // движок Яндекс Браузера — Chromium 154, драйвер нужен именно этой версии
            String majorVersion = System.getProperty("yandexMajorVersion", "154");
            io.github.bonigarcia.wdm.WebDriverManager
                    .chromedriver()
                    .browserVersion(majorVersion)
                    .setup();
        }
        options.addArguments("--start-maximized");
        driver = new ChromeDriver(options);
        driver.get(BASE_URL);
    }

    private String findYandexBinary() {
        String fromProperty = System.getProperty("yandexBinary");
        if (fromProperty != null && new File(fromProperty).exists()) {
            return fromProperty;
        }
        String[] candidates = {
                System.getenv("LOCALAPPDATA") + "\\Yandex\\YandexBrowser\\Application\\browser.exe",
                "C:\\Program Files\\Yandex\\YandexBrowser\\Application\\browser.exe",
                "C:\\Program Files (x86)\\Yandex\\YandexBrowser\\Application\\browser.exe"
        };
        for (String path : candidates) {
            if (path != null && new File(path).exists()) return path;
        }
        return null;
    }
}