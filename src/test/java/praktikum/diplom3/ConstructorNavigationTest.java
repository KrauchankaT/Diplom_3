package praktikum.diplom3;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import praktikum.diplom3.api.UserApiClient;
import praktikum.diplom3.pom.HeaderComponent;
import praktikum.diplom3.pom.LoginPage;
import praktikum.diplom3.pom.MainPage;
import praktikum.diplom3.pom.PersonalAccountPage;
import praktikum.diplom3.pom.RegistrationPage;
import praktikum.diplom3.steps.Steps;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Epic("UI. Part3")
@Feature("Переход из личного кабинета в конструктор")
public class ConstructorNavigationTest extends BaseTest {
    private static final String NAME = "Иван";
    private static final String PASSWORD = "password123";

    private MainPage mainPage;
    private LoginPage loginPage;
    private RegistrationPage registrationPage;
    private PersonalAccountPage personalAccountPage;
    private HeaderComponent header;
    private UserApiClient userApiClient;
    private Steps steps;
    private String email;
    private String accessToken;

    @BeforeEach
    public void createUser() {
        mainPage = new MainPage();
        loginPage = new LoginPage();
        registrationPage = new RegistrationPage();
        personalAccountPage = new PersonalAccountPage();
        header = new HeaderComponent();
        userApiClient = new UserApiClient();
        steps = new Steps(webDriver);

        email = "nav_" + System.nanoTime() + "@example.com";
        accessToken = userApiClient.createUser(NAME, email, PASSWORD);
    }

    @AfterEach
    public void deleteUser() {
        if (accessToken != null) {
            userApiClient.deleteUser(accessToken);
        }
    }

    @Test
    @DisplayName("Переход в конструктор по кнопке «Конструктор» из личного кабинета")
    @Story("Переход по кнопке «Конструктор» из личного кабинета")
    @Description("Проверяем, что из личного кабинета по кнопке «Конструктор» открывается главная страница конструктора")
    public void constructorFromPersonalAccountTest() {
        login();

        steps.clickWhenClickable(mainPage.getPersonalAccountButton())
                .waitForVisibility(personalAccountPage.getLogoutButton())
                .clickWhenClickable(header.getConstructorButton());

        assertOnMainPage();
    }

    @Test
    @DisplayName("Переход в конструктор по логотипу Stellar Burgers из личного кабинета")
    @Story("Переход по логотипу Stellar Burgers из личного кабинета")
    @Description("Проверяем, что из личного кабинета по клику на логотип Stellar Burgers открывается главная страница конструктора")
    public void logoFromPersonalAccountTest() {
        login();

        steps.clickWhenClickable(mainPage.getPersonalAccountButton())
                .waitForVisibility(personalAccountPage.getLogoutButton())
                .clickWhenClickable(header.getLogoButton());

        assertOnMainPage();
    }

    @Test
    @DisplayName("Переход в конструктор по кнопке «Конструктор» со страницы входа")
    @Story("Переход по кнопке «Конструктор» со страницы входа")
    @Description("Проверяем, что со страницы входа по кнопке «Конструктор» открывается главная страница конструктора")
    public void constructorFromLoginPageTest() {
        steps.open(loginPage.getUrl())
                .waitForVisibility(loginPage.getLoginHeading())
                .clickWhenClickable(header.getConstructorButton());

        assertOnMainPage();
    }

    @Test
    @DisplayName("Переход в конструктор по логотипу Stellar Burgers со страницы входа")
    @Story("Переход по логотипу Stellar Burgers со страницы входа")
    @Description("Проверяем, что со страницы входа по клику на логотип Stellar Burgers открывается главная страница конструктора")
    public void logoFromLoginPageTest() {
        steps.open(loginPage.getUrl())
                .waitForVisibility(loginPage.getLoginHeading())
                .clickWhenClickable(header.getLogoButton());

        assertOnMainPage();
    }

    @Test
    @DisplayName("Переход в конструктор по кнопке «Конструктор» со страницы регистрации")
    @Story("Переход по кнопке «Конструктор» со страницы регистрации")
    @Description("Проверяем, что со страницы регистрации по кнопке «Конструктор» открывается главная страница конструктора")
    public void constructorFromRegistrationPageTest() {
        steps.open(registrationPage.getUrl())
                .waitForVisibility(registrationPage.getRegistrationHeading())
                .clickWhenClickable(header.getConstructorButton());

        assertOnMainPage();
    }

    @Test
    @DisplayName("Переход в конструктор по логотипу Stellar Burgers со страницы регистрации")
    @Story("Переход по логотипу Stellar Burgers со страницы регистрации")
    @Description("Проверяем, что со страницы регистрации по клику на логотип Stellar Burgers открывается главная страница конструктора")
    public void logoFromRegistrationPageTest() {
        steps.open(registrationPage.getUrl())
                .waitForVisibility(registrationPage.getRegistrationHeading())
                .clickWhenClickable(header.getLogoButton());

        assertOnMainPage();
    }

    private void login() {
        steps.open(loginPage.getUrl())
                .waitForVisibility(loginPage.getLoginHeading())
                .enterText(loginPage.getEmailInput(), email)
                .enterText(loginPage.getPasswordInput(), PASSWORD)
                .clickWhenClickable(loginPage.getSubmitLoginButton())
                .waitForUrlToBe(mainPage.getUrl());
    }

    private void assertOnMainPage() {
        steps.waitForUrlToBe(mainPage.getUrl());
        assertEquals(mainPage.getUrl(), steps.getCurrentUrl(),
                "Должна открыться главная страница конструктора");
    }
}
