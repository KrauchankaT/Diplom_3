package praktikum.diplom3.pom;

import org.openqa.selenium.By;

public class HeaderComponent {

    //Кнопка "Конструктор"
    private final By constructorButton = By.xpath("//p[normalize-space()='Конструктор']");

    //Логотип Stellar Burgers
    private final By logoButton = By.cssSelector("div[class*='AppHeader_header__logo']");

    public By getConstructorButton() {
        return constructorButton;
    }

    public By getLogoButton() {
        return logoButton;
    }
}
