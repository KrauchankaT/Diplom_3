package praktikum.diplom3;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import praktikum.diplom3.driver.WebDriverCreator;

public class BaseTest {
    protected WebDriver webDriver;

    @BeforeEach
    public void setUp(){
        webDriver = WebDriverCreator.createDriver();
    }

    @AfterEach
    public void tearDown(){
        webDriver.quit();
    }
}
