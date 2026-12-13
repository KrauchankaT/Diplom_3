package praktikum.diplom3.pom;

import org.openqa.selenium.By;

public class MainPage {

    // Главная страница
    private final String url = "https://qa-stellarburgers.education-services.ru/";

    //Кнопка "Войти в аккаунт"
    private final By loginButton = By.xpath("//button[normalize-space()='Войти в аккаунт']");

    //Кнопка "Личный Кабинет"
    private final By personalAccountButton = By.xpath("//p[normalize-space()='Личный Кабинет']");

    //Вкладка раздела конструктора: «Булки», «Соусы», «Начинки»
    private final String constructorTabTemplate =
            "//div[contains(@class, 'tab_tab__') and .//span[normalize-space()='%s']]";

    //Активная вкладка конструктора (на div повешен класс tab_tab_type_current)
    private final By activeConstructorTab =
            By.xpath("//div[contains(@class, 'tab_tab_type_current__')]");

    public String getUrl() {
        return url;
    }

    public By getLoginButton() {
        return loginButton;
    }

    public By getPersonalAccountButton() {
        return personalAccountButton;
    }

    public By getConstructorTab(String tabName) {
        return By.xpath(String.format(constructorTabTemplate, tabName));
    }

    public By getActiveConstructorTab() {
        return activeConstructorTab;
    }
}
