package praktikum.diplom3.driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.nio.file.Paths;


public class WebDriverCreator {

    private static final String WEBDRIVERS = "C:\\WebDrivers";
    private static final String YANDEX_BROWSER_DRIVER_FILENAME = "yandexdriver.exe";
    private static final String YANDEX_BROWSER_PATH =
            "C:\\Users\\kravc\\AppData\\Local\\Yandex\\YandexBrowser\\Application\\browser.exe";

    public static WebDriver createDriver() {
        String browser = System.getProperty("browser");
        if (browser == null) {
            return createChromeDriver();
        }

        switch (browser.toLowerCase()) {
            case "yandex":
                return createYandexDriver();
            case "chrome":
            default:
                return createChromeDriver();
        }
    }

    private static WebDriver createChromeDriver() {
        ChromeOptions options = new ChromeOptions();
        return new ChromeDriver(options);
    }

    private static WebDriver createYandexDriver() {
        //путь к yandexdriver (форк chromedriver от Яндекса)
        System.setProperty("webdriver.chrome.driver",
                Paths.get(WEBDRIVERS, YANDEX_BROWSER_DRIVER_FILENAME).toString());
        ChromeOptions options = new ChromeOptions();
        options.setBinary(YANDEX_BROWSER_PATH);
        return new ChromeDriver(options);
    }

}
